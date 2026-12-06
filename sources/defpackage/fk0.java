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
public class fk0 extends ks4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public qk0 m0;

    @Override
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && x0e.b(this.m0.c())) {
            qk0 qk0Var = this.m0;
            qk0Var.o = true;
            this.l0.postDelayed(new ek0(qk0Var, (byte) 2), 250L);
        }
    }

    @Override
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT < 29 && !this.m0.m) {
            ns4 k = k();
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
                    V(10, ate.a(n(), 10));
                }
            }
            qk0 qk0Var = this.m0;
            fj2 fj2Var = qk0Var.g;
            if (fj2Var == null) {
                fj2Var = new fj2((byte) 13, false);
                qk0Var.g = fj2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) fj2Var.b;
            if (cancellationSignal != null) {
                try {
                    cc1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                fj2Var.b = null;
            }
            r41 r41Var = (r41) fj2Var.c;
            if (r41Var != null) {
                try {
                    r41Var.h();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                fj2Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            ne0 ne0Var = new ne0(p());
            ne0Var.h(this);
            ne0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : n.getResources().getStringArray(2130903046)) {
                    if (str.equals(str2)) {
                        qk0 qk0Var = this.m0;
                        qk0Var.n = true;
                        this.l0.postDelayed(new ek0(qk0Var, (byte) 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void Q() {
        this.m0.k = false;
        if (t()) {
            pt4 p = p();
            gl4 gl4Var = (gl4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (gl4Var != null) {
                if (gl4Var.t()) {
                    gl4Var.O(false);
                    return;
                }
                ne0 ne0Var = new ne0(p);
                ne0Var.h(gl4Var);
                ne0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        if (Build.VERSION.SDK_INT <= 28 && x0e.b(this.m0.c())) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ns4 k = k();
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
            if (n == null || n.getPackageManager() == null || !c18.a(n.getPackageManager())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T() {
        String str;
        ns4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = e26.a(k);
        if (a == null) {
            U(12, q(2131689618));
            return;
        }
        qk0 qk0Var = this.m0;
        mk0 mk0Var = qk0Var.d;
        String str2 = null;
        if (mk0Var != null) {
            str = mk0Var.a;
        } else {
            str = null;
        }
        qk0Var.getClass();
        mk0 mk0Var2 = this.m0.d;
        if (mk0Var2 != null) {
            str2 = mk0Var2.b;
        }
        Intent a2 = zj0.a(a, str, str2);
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
        qk0 qk0Var = this.m0;
        if (qk0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!qk0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            qk0Var.l = false;
            Executor executor = qk0Var.b;
            if (executor == null) {
                executor = new dk0((byte) 1);
            }
            executor.execute(new vj0(this, i, charSequence, (byte) 0));
        }
    }

    public final void W(kk0 kk0Var) {
        qk0 qk0Var = this.m0;
        if (!qk0Var.l) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            qk0Var.l = false;
            Executor executor = qk0Var.b;
            if (executor == null) {
                executor = new dk0((byte) 1);
            }
            executor.execute(new dw4(this, kk0Var, false, (byte) 3));
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(2131689578);
        }
        this.m0.d(2);
        qk0 qk0Var = this.m0;
        jo7 jo7Var = qk0Var.y;
        if (jo7Var == null) {
            jo7Var = new jo7();
            qk0Var.y = jo7Var;
        }
        qk0.f(jo7Var, charSequence);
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
            qk0 qk0Var = this.m0;
            qk0Var.k = true;
            qk0Var.l = true;
            String str4 = null;
            r5 = null;
            r5 = null;
            r5 = null;
            uo3 uo3Var = null;
            if (S()) {
                Context applicationContext = K().getApplicationContext();
                FingerprintManager c = il4.c(applicationContext);
                if (c != null && il4.e(c)) {
                    FingerprintManager c2 = il4.c(applicationContext);
                    if (c2 != null && il4.d(c2)) {
                        i = 0;
                    } else {
                        i = 11;
                    }
                } else {
                    i = 12;
                }
                if (i != 0) {
                    U(i, ate.a(applicationContext, i));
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
                    this.l0.postDelayed(new wj0(this, (byte) 1), 500L);
                    gl4 gl4Var = new gl4();
                    pt4 p = p();
                    gl4Var.y0 = false;
                    gl4Var.z0 = true;
                    ne0 ne0Var = new ne0(p);
                    ne0Var.o = true;
                    ne0Var.f(0, gl4Var, "androidx.biometric.FingerprintDialogFragment");
                    ne0Var.e(false, true);
                    qk0 qk0Var2 = this.m0;
                    qk0Var2.j = (byte) 0;
                    lk0 lk0Var = qk0Var2.e;
                    if (lk0Var != null) {
                        Cipher cipher = lk0Var.b;
                        if (cipher != null) {
                            uo3Var = new uo3(cipher);
                        } else {
                            Signature signature = lk0Var.a;
                            if (signature != null) {
                                uo3Var = new uo3(signature);
                            } else {
                                Mac mac = lk0Var.c;
                                if (mac != null) {
                                    uo3Var = new uo3(mac);
                                } else if (Build.VERSION.SDK_INT >= 30 && lk0Var.d != null) {
                                    Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                }
                            }
                        }
                    }
                    qk0 qk0Var3 = this.m0;
                    fj2 fj2Var = qk0Var3.g;
                    if (fj2Var == null) {
                        fj2Var = new fj2((byte) 13, false);
                        qk0Var3.g = fj2Var;
                    }
                    r41 r41Var = (r41) fj2Var.c;
                    if (r41Var == null) {
                        r41Var = new r41((byte) 1);
                        fj2Var.c = r41Var;
                    }
                    qk0 qk0Var4 = this.m0;
                    y50 y50Var = qk0Var4.f;
                    if (y50Var == null) {
                        y50Var = new y50(new ok0(qk0Var4));
                        qk0Var4.f = y50Var;
                    }
                    mhd mhdVar = y50Var.b;
                    if (mhdVar == null) {
                        mhdVar = new mhd(y50Var);
                        y50Var.b = mhdVar;
                    }
                    try {
                        synchronized (r41Var) {
                            if (((CancellationSignal) r41Var.c) == null) {
                                CancellationSignal cancellationSignal2 = new CancellationSignal();
                                r41Var.c = cancellationSignal2;
                                if (r41Var.b) {
                                    cancellationSignal2.cancel();
                                }
                            }
                            cancellationSignal = (CancellationSignal) r41Var.c;
                        }
                        FingerprintManager c3 = il4.c(applicationContext);
                        if (c3 != null) {
                            il4.a(c3, il4.g(uo3Var), cancellationSignal, new hl4(mhdVar));
                            return;
                        }
                        return;
                    } catch (NullPointerException e) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                        U(1, ate.a(applicationContext, 1));
                        return;
                    }
                } else {
                    return;
                }
            }
            BiometricPrompt.Builder d = ak0.d(K().getApplicationContext());
            qk0 qk0Var5 = this.m0;
            mk0 mk0Var = qk0Var5.d;
            if (mk0Var != null) {
                str = mk0Var.a;
            } else {
                str = null;
            }
            qk0Var5.getClass();
            mk0 mk0Var2 = this.m0.d;
            if (mk0Var2 != null) {
                str2 = mk0Var2.b;
            } else {
                str2 = null;
            }
            if (str != null) {
                ak0.g(d, str);
            }
            if (str2 != null) {
                ak0.e(d, str2);
            }
            qk0 qk0Var6 = this.m0;
            String str7 = qk0Var6.i;
            if (str7 != null) {
                str4 = str7;
            } else {
                mk0 mk0Var3 = qk0Var6.d;
                if (mk0Var3 != null && (str4 = mk0Var3.c) == null) {
                    str4 = "";
                }
            }
            if (!TextUtils.isEmpty(str4)) {
                Executor executor = this.m0.b;
                if (executor == null) {
                    executor = new dk0((byte) 1);
                }
                qk0 qk0Var7 = this.m0;
                pk0 pk0Var = qk0Var7.h;
                if (pk0Var == null) {
                    pk0Var = new pk0(qk0Var7);
                    qk0Var7.h = pk0Var;
                }
                ak0.f(d, str4, executor, pk0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                mk0 mk0Var4 = this.m0.d;
                bk0.a(d, true);
            }
            int c4 = this.m0.c();
            if (i2 >= 30) {
                ck0.a(d, c4);
            } else if (i2 >= 29) {
                bk0.b(d, x0e.b(c4));
            }
            BiometricPrompt c5 = ak0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b = noe.b(this.m0.e);
            qk0 qk0Var8 = this.m0;
            fj2 fj2Var2 = qk0Var8.g;
            if (fj2Var2 == null) {
                fj2Var2 = new fj2((byte) 13, false);
                qk0Var8.g = fj2Var2;
            }
            CancellationSignal cancellationSignal3 = (CancellationSignal) fj2Var2.b;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = cc1.b();
                fj2Var2.b = cancellationSignal3;
            }
            dk0 dk0Var = new dk0((byte) 0);
            qk0 qk0Var9 = this.m0;
            y50 y50Var2 = qk0Var9.f;
            if (y50Var2 == null) {
                y50Var2 = new y50(new ok0(qk0Var9));
                qk0Var9.f = y50Var2;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = y50Var2.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = v50.a(y50Var2.c);
                y50Var2.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b == null) {
                    ak0.b(c5, cancellationSignal3, dk0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    ak0.a(c5, b, cancellationSignal3, dk0Var, biometricPrompt$AuthenticationCallback);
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
                W(new kk0(null, 1));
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
        qk0 qk0Var = (qk0) new sg9(k()).i(qk0.class);
        this.m0 = qk0Var;
        jo7 jo7Var = qk0Var.p;
        if (jo7Var == null) {
            jo7Var = new jo7();
            qk0Var.p = jo7Var;
        }
        jo7Var.d(this, new xj0(this, (byte) 0));
        qk0 qk0Var2 = this.m0;
        jo7 jo7Var2 = qk0Var2.q;
        if (jo7Var2 == null) {
            jo7Var2 = new jo7();
            qk0Var2.q = jo7Var2;
        }
        jo7Var2.d(this, new yj0(this, (byte) 0));
        qk0 qk0Var3 = this.m0;
        jo7 jo7Var3 = qk0Var3.r;
        if (jo7Var3 == null) {
            jo7Var3 = new jo7();
            qk0Var3.r = jo7Var3;
        }
        jo7Var3.d(this, new in6(this));
        qk0 qk0Var4 = this.m0;
        jo7 jo7Var4 = qk0Var4.s;
        if (jo7Var4 == null) {
            jo7Var4 = new jo7();
            qk0Var4.s = jo7Var4;
        }
        jo7Var4.d(this, new mhd(this));
        qk0 qk0Var5 = this.m0;
        jo7 jo7Var5 = qk0Var5.t;
        if (jo7Var5 == null) {
            jo7Var5 = new jo7();
            qk0Var5.t = jo7Var5;
        }
        jo7Var5.d(this, new xj0(this, (byte) 1));
        qk0 qk0Var6 = this.m0;
        jo7 jo7Var6 = qk0Var6.v;
        if (jo7Var6 == null) {
            jo7Var6 = new jo7();
            qk0Var6.v = jo7Var6;
        }
        jo7Var6.d(this, new yj0(this, (byte) 1));
    }
}
