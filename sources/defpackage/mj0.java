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
public class mj0 extends fr4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public xj0 m0;

    @Override
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && ayd.b(this.m0.c())) {
            xj0 xj0Var = this.m0;
            xj0Var.o = true;
            this.l0.postDelayed(new lj0(xj0Var, (byte) 2), 250L);
        }
    }

    @Override
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT < 29 && !this.m0.m) {
            ir4 k = k();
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
                    V(10, dqe.a(n(), 10));
                }
            }
            xj0 xj0Var = this.m0;
            ni2 ni2Var = xj0Var.g;
            if (ni2Var == null) {
                ni2Var = new ni2((byte) 14, false);
                xj0Var.g = ni2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) ni2Var.b;
            if (cancellationSignal != null) {
                try {
                    kb1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                ni2Var.b = null;
            }
            z31 z31Var = (z31) ni2Var.c;
            if (z31Var != null) {
                try {
                    z31Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                ni2Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            ud0 ud0Var = new ud0(p());
            ud0Var.h(this);
            ud0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : n.getResources().getStringArray(2130903046)) {
                    if (str.equals(str2)) {
                        xj0 xj0Var = this.m0;
                        xj0Var.n = true;
                        this.l0.postDelayed(new lj0(xj0Var, (byte) 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void Q() {
        this.m0.k = false;
        if (t()) {
            is4 p = p();
            ak4 ak4Var = (ak4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (ak4Var != null) {
                if (ak4Var.t()) {
                    ak4Var.O(false);
                    return;
                }
                ud0 ud0Var = new ud0(p);
                ud0Var.h(ak4Var);
                ud0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        if (Build.VERSION.SDK_INT <= 28 && ayd.b(this.m0.c())) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ir4 k = k();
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
            if (n == null || n.getPackageManager() == null || !uy7.a(n.getPackageManager())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T() {
        String str;
        ir4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = u06.a(k);
        if (a == null) {
            U(12, q(2131689618));
            return;
        }
        xj0 xj0Var = this.m0;
        tj0 tj0Var = xj0Var.d;
        String str2 = null;
        if (tj0Var != null) {
            str = tj0Var.a;
        } else {
            str = null;
        }
        xj0Var.getClass();
        tj0 tj0Var2 = this.m0.d;
        if (tj0Var2 != null) {
            str2 = tj0Var2.b;
        }
        Intent a2 = gj0.a(a, str, str2);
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
        xj0 xj0Var = this.m0;
        if (xj0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!xj0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            xj0Var.l = false;
            Executor executor = xj0Var.b;
            if (executor == null) {
                executor = new kj0((byte) 1);
            }
            executor.execute(new cj0(this, i, charSequence, (byte) 0));
        }
    }

    public final void W(rj0 rj0Var) {
        xj0 xj0Var = this.m0;
        if (!xj0Var.l) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            xj0Var.l = false;
            Executor executor = xj0Var.b;
            if (executor == null) {
                executor = new kj0((byte) 1);
            }
            executor.execute(new vu4(this, rj0Var, false, (byte) 3));
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(2131689578);
        }
        this.m0.d(2);
        xj0 xj0Var = this.m0;
        bn7 bn7Var = xj0Var.y;
        if (bn7Var == null) {
            bn7Var = new bn7();
            xj0Var.y = bn7Var;
        }
        xj0.f(bn7Var, charSequence);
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
            xj0 xj0Var = this.m0;
            xj0Var.k = true;
            xj0Var.l = true;
            String str4 = null;
            r5 = null;
            r5 = null;
            r5 = null;
            un3 un3Var = null;
            if (S()) {
                Context applicationContext = K().getApplicationContext();
                FingerprintManager c = ck4.c(applicationContext);
                if (c != null && ck4.e(c)) {
                    FingerprintManager c2 = ck4.c(applicationContext);
                    if (c2 != null && ck4.d(c2)) {
                        i = 0;
                    } else {
                        i = 11;
                    }
                } else {
                    i = 12;
                }
                if (i != 0) {
                    U(i, dqe.a(applicationContext, i));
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
                    this.l0.postDelayed(new dj0(this, (byte) 1), 500L);
                    ak4 ak4Var = new ak4();
                    is4 p = p();
                    ak4Var.y0 = false;
                    ak4Var.z0 = true;
                    ud0 ud0Var = new ud0(p);
                    ud0Var.o = true;
                    ud0Var.f(0, ak4Var, "androidx.biometric.FingerprintDialogFragment");
                    ud0Var.e(false, true);
                    xj0 xj0Var2 = this.m0;
                    xj0Var2.j = (byte) 0;
                    sj0 sj0Var = xj0Var2.e;
                    if (sj0Var != null) {
                        Cipher cipher = sj0Var.b;
                        if (cipher != null) {
                            un3Var = new un3(cipher);
                        } else {
                            Signature signature = sj0Var.a;
                            if (signature != null) {
                                un3Var = new un3(signature);
                            } else {
                                Mac mac = sj0Var.c;
                                if (mac != null) {
                                    un3Var = new un3(mac);
                                } else if (Build.VERSION.SDK_INT >= 30 && sj0Var.d != null) {
                                    Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                }
                            }
                        }
                    }
                    xj0 xj0Var3 = this.m0;
                    ni2 ni2Var = xj0Var3.g;
                    if (ni2Var == null) {
                        ni2Var = new ni2((byte) 14, false);
                        xj0Var3.g = ni2Var;
                    }
                    z31 z31Var = (z31) ni2Var.c;
                    if (z31Var == null) {
                        z31Var = new z31((byte) 1);
                        ni2Var.c = z31Var;
                    }
                    xj0 xj0Var4 = this.m0;
                    f50 f50Var = xj0Var4.f;
                    if (f50Var == null) {
                        f50Var = new f50(new vj0(xj0Var4));
                        xj0Var4.f = f50Var;
                    }
                    oed oedVar = f50Var.b;
                    if (oedVar == null) {
                        oedVar = new oed(f50Var);
                        f50Var.b = oedVar;
                    }
                    try {
                        synchronized (z31Var) {
                            if (((CancellationSignal) z31Var.c) == null) {
                                CancellationSignal cancellationSignal2 = new CancellationSignal();
                                z31Var.c = cancellationSignal2;
                                if (z31Var.b) {
                                    cancellationSignal2.cancel();
                                }
                            }
                            cancellationSignal = (CancellationSignal) z31Var.c;
                        }
                        FingerprintManager c3 = ck4.c(applicationContext);
                        if (c3 != null) {
                            ck4.a(c3, ck4.g(un3Var), cancellationSignal, new bk4(oedVar));
                            return;
                        }
                        return;
                    } catch (NullPointerException e) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                        U(1, dqe.a(applicationContext, 1));
                        return;
                    }
                } else {
                    return;
                }
            }
            BiometricPrompt.Builder d = hj0.d(K().getApplicationContext());
            xj0 xj0Var5 = this.m0;
            tj0 tj0Var = xj0Var5.d;
            if (tj0Var != null) {
                str = tj0Var.a;
            } else {
                str = null;
            }
            xj0Var5.getClass();
            tj0 tj0Var2 = this.m0.d;
            if (tj0Var2 != null) {
                str2 = tj0Var2.b;
            } else {
                str2 = null;
            }
            if (str != null) {
                hj0.g(d, str);
            }
            if (str2 != null) {
                hj0.e(d, str2);
            }
            xj0 xj0Var6 = this.m0;
            String str7 = xj0Var6.i;
            if (str7 != null) {
                str4 = str7;
            } else {
                tj0 tj0Var3 = xj0Var6.d;
                if (tj0Var3 != null && (str4 = tj0Var3.c) == null) {
                    str4 = "";
                }
            }
            if (!TextUtils.isEmpty(str4)) {
                Executor executor = this.m0.b;
                if (executor == null) {
                    executor = new kj0((byte) 1);
                }
                xj0 xj0Var7 = this.m0;
                wj0 wj0Var = xj0Var7.h;
                if (wj0Var == null) {
                    wj0Var = new wj0(xj0Var7);
                    xj0Var7.h = wj0Var;
                }
                hj0.f(d, str4, executor, wj0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                tj0 tj0Var4 = this.m0.d;
                ij0.a(d, true);
            }
            int c4 = this.m0.c();
            if (i2 >= 30) {
                jj0.a(d, c4);
            } else if (i2 >= 29) {
                ij0.b(d, ayd.b(c4));
            }
            BiometricPrompt c5 = hj0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b = qle.b(this.m0.e);
            xj0 xj0Var8 = this.m0;
            ni2 ni2Var2 = xj0Var8.g;
            if (ni2Var2 == null) {
                ni2Var2 = new ni2((byte) 14, false);
                xj0Var8.g = ni2Var2;
            }
            CancellationSignal cancellationSignal3 = (CancellationSignal) ni2Var2.b;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = kb1.b();
                ni2Var2.b = cancellationSignal3;
            }
            kj0 kj0Var = new kj0((byte) 0);
            xj0 xj0Var9 = this.m0;
            f50 f50Var2 = xj0Var9.f;
            if (f50Var2 == null) {
                f50Var2 = new f50(new vj0(xj0Var9));
                xj0Var9.f = f50Var2;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = f50Var2.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = c50.a(f50Var2.c);
                f50Var2.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b == null) {
                    hj0.b(c5, cancellationSignal3, kj0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    hj0.a(c5, b, cancellationSignal3, kj0Var, biometricPrompt$AuthenticationCallback);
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
                W(new rj0(null, 1));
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
        xj0 xj0Var = (xj0) new tm8(k()).r(xj0.class);
        this.m0 = xj0Var;
        bn7 bn7Var = xj0Var.p;
        if (bn7Var == null) {
            bn7Var = new bn7();
            xj0Var.p = bn7Var;
        }
        bn7Var.d(this, new ej0(this, (byte) 0));
        xj0 xj0Var2 = this.m0;
        bn7 bn7Var2 = xj0Var2.q;
        if (bn7Var2 == null) {
            bn7Var2 = new bn7();
            xj0Var2.q = bn7Var2;
        }
        bn7Var2.d(this, new fj0(this, (byte) 0));
        xj0 xj0Var3 = this.m0;
        bn7 bn7Var3 = xj0Var3.r;
        if (bn7Var3 == null) {
            bn7Var3 = new bn7();
            xj0Var3.r = bn7Var3;
        }
        bn7Var3.d(this, new xl6(this, (byte) 9));
        xj0 xj0Var4 = this.m0;
        bn7 bn7Var4 = xj0Var4.s;
        if (bn7Var4 == null) {
            bn7Var4 = new bn7();
            xj0Var4.s = bn7Var4;
        }
        bn7Var4.d(this, new oed(this));
        xj0 xj0Var5 = this.m0;
        bn7 bn7Var5 = xj0Var5.t;
        if (bn7Var5 == null) {
            bn7Var5 = new bn7();
            xj0Var5.t = bn7Var5;
        }
        bn7Var5.d(this, new ej0(this, (byte) 1));
        xj0 xj0Var6 = this.m0;
        bn7 bn7Var6 = xj0Var6.v;
        if (bn7Var6 == null) {
            bn7Var6 = new bn7();
            xj0Var6.v = bn7Var6;
        }
        bn7Var6.d(this, new fj0(this, (byte) 1));
    }
}
