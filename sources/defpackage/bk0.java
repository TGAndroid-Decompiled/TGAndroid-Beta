package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public class bk0 extends jq4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public mk0 m0;

    @Override
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && xud.b(this.m0.c())) {
            mk0 mk0Var = this.m0;
            mk0Var.o = true;
            this.l0.postDelayed(new ak0(mk0Var, (byte) 2), 250L);
        }
    }

    @Override
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT < 29 && !this.m0.m) {
            mq4 k = k();
            if (k == null || !k.isChangingConfigurations()) {
                O(0);
            }
        }
    }

    public final void O(int i) {
        if (i == 3 || !this.m0.o) {
            if (S()) {
                this.m0.j = i;
                if (i == 1) {
                    V(10, tne.a(n(), 10));
                }
            }
            mk0 mk0Var = this.m0;
            nz6 nz6Var = mk0Var.g;
            if (nz6Var == null) {
                nz6Var = new nz6((byte) 13);
                mk0Var.g = nz6Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) nz6Var.b;
            if (cancellationSignal != null) {
                try {
                    yb1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                nz6Var.b = null;
            }
            n41 n41Var = (n41) nz6Var.c;
            if (n41Var != null) {
                try {
                    n41Var.h();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                nz6Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            ke0 ke0Var = new ke0(p());
            ke0Var.h(this);
            ke0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : n.getResources().getStringArray(2130903046)) {
                    if (str.equals(str2)) {
                        mk0 mk0Var = this.m0;
                        mk0Var.n = true;
                        this.l0.postDelayed(new ak0(mk0Var, (byte) 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void Q() {
        this.m0.k = false;
        if (t()) {
            mr4 p = p();
            gj4 gj4Var = (gj4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (gj4Var != null) {
                if (gj4Var.t()) {
                    gj4Var.O(false);
                    return;
                }
                ke0 ke0Var = new ke0(p);
                ke0Var.h(gj4Var);
                ke0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        if (Build.VERSION.SDK_INT <= 28 && xud.b(this.m0.c())) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            mq4 k = k();
            if (k != null && this.m0.e != null) {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i == 28) {
                    if (str != null) {
                        for (String str3 : k.getResources().getStringArray(2130903045)) {
                            if (str.equalsIgnoreCase(str3)) {
                                break;
                            }
                        }
                    }
                    String str4 = Build.MODEL;
                    if (str4 != null) {
                        for (String str5 : k.getResources().getStringArray(2130903044)) {
                            if (!str4.startsWith(str5)) {
                            }
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            Context n = n();
            if (n == null || n.getPackageManager() == null || !ww7.a(n.getPackageManager())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T() {
        String str;
        mq4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = pz5.a(k);
        if (a == null) {
            U(12, q(2131689618));
            return;
        }
        mk0 mk0Var = this.m0;
        ik0 ik0Var = mk0Var.d;
        String str2 = null;
        if (ik0Var != null) {
            str = ik0Var.a;
        } else {
            str = null;
        }
        mk0Var.getClass();
        ik0 ik0Var2 = this.m0.d;
        if (ik0Var2 != null) {
            str2 = ik0Var2.b;
        }
        Intent a2 = vj0.a(a, str, str2);
        if (a2 == null) {
            U(14, q(2131689617));
            return;
        }
        this.m0.m = true;
        if (S()) {
            Q();
        }
        a2.setFlags(134742016);
        startActivityForResult(a2, 1);
    }

    public final void U(int i, CharSequence charSequence) {
        V(i, charSequence);
        P();
    }

    public final void V(int i, CharSequence charSequence) {
        mk0 mk0Var = this.m0;
        if (mk0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!mk0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            mk0Var.l = false;
            Executor executor = mk0Var.b;
            if (executor == null) {
                executor = new zj0((byte) 1);
            }
            executor.execute(new rj0(this, i, charSequence, (byte) 0));
        }
    }

    public final void W(gk0 gk0Var) {
        mk0 mk0Var = this.m0;
        if (!mk0Var.l) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            mk0Var.l = false;
            Executor executor = mk0Var.b;
            if (executor == null) {
                executor = new zj0((byte) 1);
            }
            executor.execute(new zt4(this, gk0Var, false, (byte) 3));
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(2131689578);
        }
        this.m0.d(2);
        mk0 mk0Var = this.m0;
        vl7 vl7Var = mk0Var.y;
        if (vl7Var == null) {
            vl7Var = new vl7();
            mk0Var.y = vl7Var;
        }
        mk0.f(vl7Var, charSequence);
    }

    public final void Y() {
        String str;
        String str2;
        String str3;
        int i;
        CancellationSignal cancellationSignal;
        if (!this.m0.k) {
            if (n() == null) {
                Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
                return;
            }
            mk0 mk0Var = this.m0;
            mk0Var.k = true;
            mk0Var.l = true;
            String str4 = null;
            r5 = null;
            r5 = null;
            r5 = null;
            wn3 wn3Var = null;
            if (S()) {
                Context applicationContext = K().getApplicationContext();
                FingerprintManager c = ij4.c(applicationContext);
                if (c != null && ij4.e(c)) {
                    FingerprintManager c2 = ij4.c(applicationContext);
                    if (c2 != null && ij4.d(c2)) {
                        i = 0;
                    } else {
                        i = 11;
                    }
                } else {
                    i = 12;
                }
                if (i != 0) {
                    U(i, tne.a(applicationContext, i));
                    return;
                } else if (t()) {
                    this.m0.u = true;
                    String str5 = Build.MODEL;
                    if (Build.VERSION.SDK_INT == 28 && str5 != null) {
                        for (String str6 : applicationContext.getResources().getStringArray(2130903047)) {
                            if (str5.startsWith(str6)) {
                                break;
                            }
                        }
                    }
                    this.l0.postDelayed(new sj0(this, (byte) 1), 500L);
                    gj4 gj4Var = new gj4();
                    mr4 p = p();
                    gj4Var.y0 = false;
                    gj4Var.z0 = true;
                    ke0 ke0Var = new ke0(p);
                    ke0Var.o = true;
                    ke0Var.f(0, gj4Var, "androidx.biometric.FingerprintDialogFragment");
                    ke0Var.e(false, true);
                    mk0 mk0Var2 = this.m0;
                    mk0Var2.j = (byte) 0;
                    hk0 hk0Var = mk0Var2.e;
                    if (hk0Var != null) {
                        Cipher cipher = hk0Var.b;
                        if (cipher != null) {
                            wn3Var = new wn3(cipher);
                        } else {
                            Signature signature = hk0Var.a;
                            if (signature != null) {
                                wn3Var = new wn3(signature);
                            } else {
                                Mac mac = hk0Var.c;
                                if (mac != null) {
                                    wn3Var = new wn3(mac);
                                } else if (Build.VERSION.SDK_INT >= 30 && hk0Var.d != null) {
                                    Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                }
                            }
                        }
                    }
                    mk0 mk0Var3 = this.m0;
                    nz6 nz6Var = mk0Var3.g;
                    if (nz6Var == null) {
                        nz6Var = new nz6((byte) 13);
                        mk0Var3.g = nz6Var;
                    }
                    n41 n41Var = (n41) nz6Var.c;
                    if (n41Var == null) {
                        n41Var = new n41((byte) 1);
                        nz6Var.c = n41Var;
                    }
                    mk0 mk0Var4 = this.m0;
                    v50 v50Var = mk0Var4.f;
                    if (v50Var == null) {
                        v50Var = new v50(new kk0(mk0Var4));
                        mk0Var4.f = v50Var;
                    }
                    jcd jcdVar = v50Var.b;
                    if (jcdVar == null) {
                        jcdVar = new jcd(v50Var, (byte) 8);
                        v50Var.b = jcdVar;
                    }
                    try {
                        synchronized (n41Var) {
                            if (((CancellationSignal) n41Var.c) == null) {
                                CancellationSignal cancellationSignal2 = new CancellationSignal();
                                n41Var.c = cancellationSignal2;
                                if (n41Var.b) {
                                    cancellationSignal2.cancel();
                                }
                            }
                            cancellationSignal = (CancellationSignal) n41Var.c;
                        }
                        FingerprintManager c3 = ij4.c(applicationContext);
                        if (c3 != null) {
                            ij4.a(c3, ij4.g(wn3Var), cancellationSignal, new hj4(jcdVar));
                            return;
                        }
                        return;
                    } catch (NullPointerException e) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                        U(1, tne.a(applicationContext, 1));
                        return;
                    }
                } else {
                    return;
                }
            }
            BiometricPrompt.Builder d = wj0.d(K().getApplicationContext());
            mk0 mk0Var5 = this.m0;
            ik0 ik0Var = mk0Var5.d;
            if (ik0Var != null) {
                str = ik0Var.a;
            } else {
                str = null;
            }
            mk0Var5.getClass();
            ik0 ik0Var2 = this.m0.d;
            if (ik0Var2 != null) {
                str2 = ik0Var2.b;
            } else {
                str2 = null;
            }
            if (str != null) {
                wj0.g(d, str);
            }
            if (str2 != null) {
                wj0.e(d, str2);
            }
            mk0 mk0Var6 = this.m0;
            String str7 = mk0Var6.i;
            if (str7 != null) {
                str4 = str7;
            } else {
                ik0 ik0Var3 = mk0Var6.d;
                if (ik0Var3 != null && (str4 = ik0Var3.c) == null) {
                    str4 = "";
                }
            }
            if (!TextUtils.isEmpty(str4)) {
                Executor executor = this.m0.b;
                if (executor == null) {
                    executor = new zj0((byte) 1);
                }
                mk0 mk0Var7 = this.m0;
                lk0 lk0Var = mk0Var7.h;
                if (lk0Var == null) {
                    lk0Var = new lk0(mk0Var7);
                    mk0Var7.h = lk0Var;
                }
                wj0.f(d, str4, executor, lk0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                ik0 ik0Var4 = this.m0.d;
                xj0.a(d, true);
            }
            int c4 = this.m0.c();
            if (i2 >= 30) {
                yj0.a(d, c4);
            } else if (i2 >= 29) {
                xj0.b(d, xud.b(c4));
            }
            BiometricPrompt c5 = wj0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b = cje.b(this.m0.e);
            mk0 mk0Var8 = this.m0;
            nz6 nz6Var2 = mk0Var8.g;
            if (nz6Var2 == null) {
                nz6Var2 = new nz6((byte) 13);
                mk0Var8.g = nz6Var2;
            }
            CancellationSignal cancellationSignal3 = (CancellationSignal) nz6Var2.b;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = yb1.b();
                nz6Var2.b = cancellationSignal3;
            }
            zj0 zj0Var = new zj0((byte) 0);
            mk0 mk0Var9 = this.m0;
            v50 v50Var2 = mk0Var9.f;
            if (v50Var2 == null) {
                v50Var2 = new v50(new kk0(mk0Var9));
                mk0Var9.f = v50Var2;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = v50Var2.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = s50.a(v50Var2.c);
                v50Var2.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b == null) {
                    wj0.b(c5, cancellationSignal3, zj0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    wj0.a(c5, b, cancellationSignal3, zj0Var, biometricPrompt$AuthenticationCallback);
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e2);
                if (n != null) {
                    str3 = n.getString(2131689578);
                } else {
                    str3 = "";
                }
                U(1, str3);
            }
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.m0.m = false;
            if (i2 == -1) {
                W(new gk0(null, 1));
            } else {
                U(10, q(2131689619));
            }
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        mk0 mk0Var = (mk0) new et8(k()).j(mk0.class);
        this.m0 = mk0Var;
        vl7 vl7Var = mk0Var.p;
        if (vl7Var == null) {
            vl7Var = new vl7();
            mk0Var.p = vl7Var;
        }
        vl7Var.d(this, new tj0(this, (byte) 0));
        mk0 mk0Var2 = this.m0;
        vl7 vl7Var2 = mk0Var2.q;
        if (vl7Var2 == null) {
            vl7Var2 = new vl7();
            mk0Var2.q = vl7Var2;
        }
        vl7Var2.d(this, new uj0(this, (byte) 0));
        mk0 mk0Var3 = this.m0;
        vl7 vl7Var3 = mk0Var3.r;
        if (vl7Var3 == null) {
            vl7Var3 = new vl7();
            mk0Var3.r = vl7Var3;
        }
        vl7Var3.d(this, new rk6(this, (byte) 8));
        mk0 mk0Var4 = this.m0;
        vl7 vl7Var4 = mk0Var4.s;
        if (vl7Var4 == null) {
            vl7Var4 = new vl7();
            mk0Var4.s = vl7Var4;
        }
        vl7Var4.d(this, new jcd(this, (byte) 10));
        mk0 mk0Var5 = this.m0;
        vl7 vl7Var5 = mk0Var5.t;
        if (vl7Var5 == null) {
            vl7Var5 = new vl7();
            mk0Var5.t = vl7Var5;
        }
        vl7Var5.d(this, new tj0(this, (byte) 1));
        mk0 mk0Var6 = this.m0;
        vl7 vl7Var6 = mk0Var6.v;
        if (vl7Var6 == null) {
            vl7Var6 = new vl7();
            mk0Var6.v = vl7Var6;
        }
        vl7Var6.d(this, new uj0(this, (byte) 1));
    }
}
