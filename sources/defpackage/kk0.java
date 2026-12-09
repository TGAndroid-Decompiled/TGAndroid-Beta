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
public class kk0 extends qs4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public vk0 m0;

    @Override
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && q1e.b(this.m0.c())) {
            vk0 vk0Var = this.m0;
            vk0Var.o = true;
            this.l0.postDelayed(new jk0(vk0Var, (byte) 2), 250L);
        }
    }

    @Override
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT < 29 && !this.m0.m) {
            ts4 k = k();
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
                    V(10, tte.a(n(), 10));
                }
            }
            vk0 vk0Var = this.m0;
            jj2 jj2Var = vk0Var.g;
            if (jj2Var == null) {
                jj2Var = new jj2((byte) 13, false);
                vk0Var.g = jj2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) jj2Var.b;
            if (cancellationSignal != null) {
                try {
                    hc1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                jj2Var.b = null;
            }
            w41 w41Var = (w41) jj2Var.c;
            if (w41Var != null) {
                try {
                    w41Var.h();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                jj2Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            se0 se0Var = new se0(p());
            se0Var.h(this);
            se0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : n.getResources().getStringArray(2130903046)) {
                    if (str.equals(str2)) {
                        vk0 vk0Var = this.m0;
                        vk0Var.n = true;
                        this.l0.postDelayed(new jk0(vk0Var, (byte) 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void Q() {
        this.m0.k = false;
        if (t()) {
            ut4 p = p();
            kl4 kl4Var = (kl4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (kl4Var != null) {
                if (kl4Var.t()) {
                    kl4Var.O(false);
                    return;
                }
                se0 se0Var = new se0(p);
                se0Var.h(kl4Var);
                se0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        if (Build.VERSION.SDK_INT <= 28 && q1e.b(this.m0.c())) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ts4 k = k();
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
            if (n == null || n.getPackageManager() == null || !h28.a(n.getPackageManager())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T() {
        String str;
        ts4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = j36.a(k);
        if (a == null) {
            U(12, q(2131689618));
            return;
        }
        vk0 vk0Var = this.m0;
        rk0 rk0Var = vk0Var.d;
        String str2 = null;
        if (rk0Var != null) {
            str = rk0Var.a;
        } else {
            str = null;
        }
        vk0Var.getClass();
        rk0 rk0Var2 = this.m0.d;
        if (rk0Var2 != null) {
            str2 = rk0Var2.b;
        }
        Intent a2 = ek0.a(a, str, str2);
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
        vk0 vk0Var = this.m0;
        if (vk0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!vk0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            vk0Var.l = false;
            Executor executor = vk0Var.b;
            if (executor == null) {
                executor = new ik0((byte) 1);
            }
            executor.execute(new ak0(this, i, charSequence, (byte) 0));
        }
    }

    public final void W(pk0 pk0Var) {
        vk0 vk0Var = this.m0;
        if (!vk0Var.l) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            vk0Var.l = false;
            Executor executor = vk0Var.b;
            if (executor == null) {
                executor = new ik0((byte) 1);
            }
            executor.execute(new iw4(this, pk0Var, false, (byte) 3));
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(2131689578);
        }
        this.m0.d(2);
        vk0 vk0Var = this.m0;
        qp7 qp7Var = vk0Var.y;
        if (qp7Var == null) {
            qp7Var = new qp7();
            vk0Var.y = qp7Var;
        }
        vk0.f(qp7Var, charSequence);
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
            vk0 vk0Var = this.m0;
            vk0Var.k = true;
            vk0Var.l = true;
            String str4 = null;
            r5 = null;
            r5 = null;
            r5 = null;
            xo3 xo3Var = null;
            if (S()) {
                Context applicationContext = K().getApplicationContext();
                FingerprintManager c = ml4.c(applicationContext);
                if (c != null && ml4.e(c)) {
                    FingerprintManager c2 = ml4.c(applicationContext);
                    if (c2 != null && ml4.d(c2)) {
                        i = 0;
                    } else {
                        i = 11;
                    }
                } else {
                    i = 12;
                }
                if (i != 0) {
                    U(i, tte.a(applicationContext, i));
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
                    this.l0.postDelayed(new bk0(this, (byte) 1), 500L);
                    kl4 kl4Var = new kl4();
                    ut4 p = p();
                    kl4Var.y0 = false;
                    kl4Var.z0 = true;
                    se0 se0Var = new se0(p);
                    se0Var.o = true;
                    se0Var.f(0, kl4Var, "androidx.biometric.FingerprintDialogFragment");
                    se0Var.e(false, true);
                    vk0 vk0Var2 = this.m0;
                    vk0Var2.j = (byte) 0;
                    qk0 qk0Var = vk0Var2.e;
                    if (qk0Var != null) {
                        Cipher cipher = qk0Var.b;
                        if (cipher != null) {
                            xo3Var = new xo3(cipher);
                        } else {
                            Signature signature = qk0Var.a;
                            if (signature != null) {
                                xo3Var = new xo3(signature);
                            } else {
                                Mac mac = qk0Var.c;
                                if (mac != null) {
                                    xo3Var = new xo3(mac);
                                } else if (Build.VERSION.SDK_INT >= 30 && qk0Var.d != null) {
                                    Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                }
                            }
                        }
                    }
                    vk0 vk0Var3 = this.m0;
                    jj2 jj2Var = vk0Var3.g;
                    if (jj2Var == null) {
                        jj2Var = new jj2((byte) 13, false);
                        vk0Var3.g = jj2Var;
                    }
                    w41 w41Var = (w41) jj2Var.c;
                    if (w41Var == null) {
                        w41Var = new w41((byte) 1);
                        jj2Var.c = w41Var;
                    }
                    vk0 vk0Var4 = this.m0;
                    d60 d60Var = vk0Var4.f;
                    if (d60Var == null) {
                        d60Var = new d60(new tk0(vk0Var4));
                        vk0Var4.f = d60Var;
                    }
                    fid fidVar = d60Var.b;
                    if (fidVar == null) {
                        fidVar = new fid(d60Var, (byte) 7);
                        d60Var.b = fidVar;
                    }
                    try {
                        synchronized (w41Var) {
                            if (((CancellationSignal) w41Var.c) == null) {
                                CancellationSignal cancellationSignal2 = new CancellationSignal();
                                w41Var.c = cancellationSignal2;
                                if (w41Var.b) {
                                    cancellationSignal2.cancel();
                                }
                            }
                            cancellationSignal = (CancellationSignal) w41Var.c;
                        }
                        FingerprintManager c3 = ml4.c(applicationContext);
                        if (c3 != null) {
                            ml4.a(c3, ml4.g(xo3Var), cancellationSignal, new ll4(fidVar));
                            return;
                        }
                        return;
                    } catch (NullPointerException e) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                        U(1, tte.a(applicationContext, 1));
                        return;
                    }
                } else {
                    return;
                }
            }
            BiometricPrompt.Builder d = fk0.d(K().getApplicationContext());
            vk0 vk0Var5 = this.m0;
            rk0 rk0Var = vk0Var5.d;
            if (rk0Var != null) {
                str = rk0Var.a;
            } else {
                str = null;
            }
            vk0Var5.getClass();
            rk0 rk0Var2 = this.m0.d;
            if (rk0Var2 != null) {
                str2 = rk0Var2.b;
            } else {
                str2 = null;
            }
            if (str != null) {
                fk0.g(d, str);
            }
            if (str2 != null) {
                fk0.e(d, str2);
            }
            vk0 vk0Var6 = this.m0;
            String str7 = vk0Var6.i;
            if (str7 != null) {
                str4 = str7;
            } else {
                rk0 rk0Var3 = vk0Var6.d;
                if (rk0Var3 != null && (str4 = rk0Var3.c) == null) {
                    str4 = "";
                }
            }
            if (!TextUtils.isEmpty(str4)) {
                Executor executor = this.m0.b;
                if (executor == null) {
                    executor = new ik0((byte) 1);
                }
                vk0 vk0Var7 = this.m0;
                uk0 uk0Var = vk0Var7.h;
                if (uk0Var == null) {
                    uk0Var = new uk0(vk0Var7);
                    vk0Var7.h = uk0Var;
                }
                fk0.f(d, str4, executor, uk0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                rk0 rk0Var4 = this.m0.d;
                gk0.a(d, true);
            }
            int c4 = this.m0.c();
            if (i2 >= 30) {
                hk0.a(d, c4);
            } else if (i2 >= 29) {
                gk0.b(d, q1e.b(c4));
            }
            BiometricPrompt c5 = fk0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b = gpe.b(this.m0.e);
            vk0 vk0Var8 = this.m0;
            jj2 jj2Var2 = vk0Var8.g;
            if (jj2Var2 == null) {
                jj2Var2 = new jj2((byte) 13, false);
                vk0Var8.g = jj2Var2;
            }
            CancellationSignal cancellationSignal3 = (CancellationSignal) jj2Var2.b;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = hc1.b();
                jj2Var2.b = cancellationSignal3;
            }
            ik0 ik0Var = new ik0((byte) 0);
            vk0 vk0Var9 = this.m0;
            d60 d60Var2 = vk0Var9.f;
            if (d60Var2 == null) {
                d60Var2 = new d60(new tk0(vk0Var9));
                vk0Var9.f = d60Var2;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = d60Var2.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = a60.a(d60Var2.c);
                d60Var2.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b == null) {
                    fk0.b(c5, cancellationSignal3, ik0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    fk0.a(c5, b, cancellationSignal3, ik0Var, biometricPrompt$AuthenticationCallback);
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
                W(new pk0(null, 1));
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
        vk0 vk0Var = (vk0) new dk9(k()).k(vk0.class);
        this.m0 = vk0Var;
        qp7 qp7Var = vk0Var.p;
        if (qp7Var == null) {
            qp7Var = new qp7();
            vk0Var.p = qp7Var;
        }
        qp7Var.d(this, new ck0(this, (byte) 0));
        vk0 vk0Var2 = this.m0;
        qp7 qp7Var2 = vk0Var2.q;
        if (qp7Var2 == null) {
            qp7Var2 = new qp7();
            vk0Var2.q = qp7Var2;
        }
        qp7Var2.d(this, new dk0(this, (byte) 0));
        vk0 vk0Var3 = this.m0;
        qp7 qp7Var3 = vk0Var3.r;
        if (qp7Var3 == null) {
            qp7Var3 = new qp7();
            vk0Var3.r = qp7Var3;
        }
        qp7Var3.d(this, new oo6(this));
        vk0 vk0Var4 = this.m0;
        qp7 qp7Var4 = vk0Var4.s;
        if (qp7Var4 == null) {
            qp7Var4 = new qp7();
            vk0Var4.s = qp7Var4;
        }
        qp7Var4.d(this, new fid(this, (byte) 9));
        vk0 vk0Var5 = this.m0;
        qp7 qp7Var5 = vk0Var5.t;
        if (qp7Var5 == null) {
            qp7Var5 = new qp7();
            vk0Var5.t = qp7Var5;
        }
        qp7Var5.d(this, new ck0(this, (byte) 1));
        vk0 vk0Var6 = this.m0;
        qp7 qp7Var6 = vk0Var6.v;
        if (qp7Var6 == null) {
            qp7Var6 = new qp7();
            vk0Var6.v = qp7Var6;
        }
        qp7Var6.d(this, new dk0(this, (byte) 1));
    }
}
