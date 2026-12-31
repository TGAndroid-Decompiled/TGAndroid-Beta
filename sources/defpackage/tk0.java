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
public class tk0 extends mr4 {
    public final Handler o0 = new Handler(Looper.getMainLooper());
    public el0 p0;

    @Override
    public final void H() {
        this.Y = true;
        if (Build.VERSION.SDK_INT == 29 && a2h.b(this.p0.c())) {
            el0 el0Var = this.p0;
            el0Var.o = true;
            this.o0.postDelayed(new sk0(el0Var, (byte) 2), 250L);
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        if (Build.VERSION.SDK_INT < 29 && !this.p0.m) {
            pr4 k = k();
            if (k == null || !k.isChangingConfigurations()) {
                O(0);
            }
        }
    }

    public final void O(int i) {
        if (i == 3 || !this.p0.o) {
            if (S()) {
                this.p0.j = i;
                if (i == 1) {
                    V(10, fwh.a(n(), 10));
                }
            }
            el0 el0Var = this.p0;
            uh2 uh2Var = el0Var.g;
            if (uh2Var == null) {
                uh2Var = new uh2((byte) 13, false);
                el0Var.g = uh2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) uh2Var.b;
            if (cancellationSignal != null) {
                try {
                    yb1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                uh2Var.b = null;
            }
            t41 t41Var = (t41) uh2Var.c;
            if (t41Var != null) {
                try {
                    t41Var.j();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                uh2Var.c = null;
            }
        }
    }

    public final void P() {
        this.p0.k = false;
        Q();
        if (!this.p0.m && t()) {
            df0 df0Var = new df0(p());
            df0Var.h(this);
            df0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : n.getResources().getStringArray(2130903046)) {
                    if (str.equals(str2)) {
                        el0 el0Var = this.p0;
                        el0Var.n = true;
                        this.o0.postDelayed(new sk0(el0Var, (byte) 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void Q() {
        this.p0.k = false;
        if (t()) {
            os4 p = p();
            jk4 jk4Var = (jk4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (jk4Var != null) {
                if (jk4Var.t()) {
                    jk4Var.O(false);
                    return;
                }
                df0 df0Var = new df0(p);
                df0Var.h(jk4Var);
                df0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        if (Build.VERSION.SDK_INT <= 28 && a2h.b(this.p0.c())) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            pr4 k = k();
            if (k != null && this.p0.e != null) {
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
            if (n == null || n.getPackageManager() == null || !u08.a(n.getPackageManager())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T() {
        String str;
        pr4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = f16.a(k);
        if (a == null) {
            U(12, q(2131689618));
            return;
        }
        el0 el0Var = this.p0;
        al0 al0Var = el0Var.d;
        String str2 = null;
        if (al0Var != null) {
            str = al0Var.a;
        } else {
            str = null;
        }
        el0Var.getClass();
        al0 al0Var2 = this.p0.d;
        if (al0Var2 != null) {
            str2 = al0Var2.b;
        }
        Intent a2 = nk0.a(a, str, str2);
        if (a2 == null) {
            U(14, q(2131689617));
            return;
        }
        this.p0.m = true;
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
        el0 el0Var = this.p0;
        if (el0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!el0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            el0Var.l = false;
            Executor executor = el0Var.b;
            if (executor == null) {
                executor = new rk0((byte) 1);
            }
            executor.execute(new jk0(this, i, charSequence, (byte) 0));
        }
    }

    public final void W(yk0 yk0Var) {
        el0 el0Var = this.p0;
        if (!el0Var.l) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            el0Var.l = false;
            Executor executor = el0Var.b;
            if (executor == null) {
                executor = new rk0((byte) 1);
            }
            executor.execute(new kv4((Object) this, (Object) yk0Var, false, (byte) 3));
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(2131689578);
        }
        this.p0.d(2);
        el0 el0Var = this.p0;
        hn7 hn7Var = el0Var.y;
        if (hn7Var == null) {
            hn7Var = new hn7();
            el0Var.y = hn7Var;
        }
        el0.f(hn7Var, charSequence);
    }

    public final void Y() {
        String str;
        String str2;
        String str3;
        int i;
        CancellationSignal cancellationSignal;
        if (!this.p0.k) {
            if (n() == null) {
                Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
                return;
            }
            el0 el0Var = this.p0;
            el0Var.k = true;
            el0Var.l = true;
            String str4 = null;
            r5 = null;
            r5 = null;
            r5 = null;
            oh2 oh2Var = null;
            if (S()) {
                Context applicationContext = K().getApplicationContext();
                FingerprintManager c = lk4.c(applicationContext);
                if (c != null && lk4.e(c)) {
                    FingerprintManager c2 = lk4.c(applicationContext);
                    if (c2 != null && lk4.d(c2)) {
                        i = 0;
                    } else {
                        i = 11;
                    }
                } else {
                    i = 12;
                }
                if (i != 0) {
                    U(i, fwh.a(applicationContext, i));
                    return;
                } else if (t()) {
                    this.p0.u = true;
                    String str5 = Build.MODEL;
                    if (Build.VERSION.SDK_INT == 28 && str5 != null) {
                        for (String str6 : applicationContext.getResources().getStringArray(2130903047)) {
                            if (str5.startsWith(str6)) {
                                break;
                            }
                        }
                    }
                    this.o0.postDelayed(new kk0(this, (byte) 1), 500L);
                    jk4 jk4Var = new jk4();
                    os4 p = p();
                    jk4Var.B0 = false;
                    jk4Var.C0 = true;
                    df0 df0Var = new df0(p);
                    df0Var.o = true;
                    df0Var.f(0, jk4Var, "androidx.biometric.FingerprintDialogFragment");
                    df0Var.e(false, true);
                    el0 el0Var2 = this.p0;
                    el0Var2.j = (byte) 0;
                    zk0 zk0Var = el0Var2.e;
                    if (zk0Var != null) {
                        Cipher cipher = zk0Var.b;
                        if (cipher != null) {
                            oh2Var = new oh2(cipher);
                        } else {
                            Signature signature = zk0Var.a;
                            if (signature != null) {
                                oh2Var = new oh2(signature);
                            } else {
                                Mac mac = zk0Var.c;
                                if (mac != null) {
                                    oh2Var = new oh2(mac);
                                } else if (Build.VERSION.SDK_INT >= 30 && zk0Var.d != null) {
                                    Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                }
                            }
                        }
                    }
                    el0 el0Var3 = this.p0;
                    uh2 uh2Var = el0Var3.g;
                    if (uh2Var == null) {
                        uh2Var = new uh2((byte) 13, false);
                        el0Var3.g = uh2Var;
                    }
                    t41 t41Var = (t41) uh2Var.c;
                    if (t41Var == null) {
                        t41Var = new t41((byte) 1);
                        uh2Var.c = t41Var;
                    }
                    el0 el0Var4 = this.p0;
                    s60 s60Var = el0Var4.f;
                    if (s60Var == null) {
                        s60Var = new s60(new cl0(el0Var4));
                        el0Var4.f = s60Var;
                    }
                    tq9 tq9Var = s60Var.b;
                    if (tq9Var == null) {
                        tq9Var = new tq9(s60Var, (byte) 8);
                        s60Var.b = tq9Var;
                    }
                    try {
                        synchronized (t41Var) {
                            if (((CancellationSignal) t41Var.c) == null) {
                                CancellationSignal cancellationSignal2 = new CancellationSignal();
                                t41Var.c = cancellationSignal2;
                                if (t41Var.b) {
                                    cancellationSignal2.cancel();
                                }
                            }
                            cancellationSignal = (CancellationSignal) t41Var.c;
                        }
                        FingerprintManager c3 = lk4.c(applicationContext);
                        if (c3 != null) {
                            lk4.a(c3, lk4.g(oh2Var), cancellationSignal, new kk4(tq9Var));
                            return;
                        }
                        return;
                    } catch (NullPointerException e) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                        U(1, fwh.a(applicationContext, 1));
                        return;
                    }
                } else {
                    return;
                }
            }
            BiometricPrompt.Builder d = ok0.d(K().getApplicationContext());
            el0 el0Var5 = this.p0;
            al0 al0Var = el0Var5.d;
            if (al0Var != null) {
                str = al0Var.a;
            } else {
                str = null;
            }
            el0Var5.getClass();
            al0 al0Var2 = this.p0.d;
            if (al0Var2 != null) {
                str2 = al0Var2.b;
            } else {
                str2 = null;
            }
            if (str != null) {
                ok0.g(d, str);
            }
            if (str2 != null) {
                ok0.e(d, str2);
            }
            el0 el0Var6 = this.p0;
            String str7 = el0Var6.i;
            if (str7 != null) {
                str4 = str7;
            } else {
                al0 al0Var3 = el0Var6.d;
                if (al0Var3 != null && (str4 = al0Var3.c) == null) {
                    str4 = "";
                }
            }
            if (!TextUtils.isEmpty(str4)) {
                Executor executor = this.p0.b;
                if (executor == null) {
                    executor = new rk0((byte) 1);
                }
                el0 el0Var7 = this.p0;
                dl0 dl0Var = el0Var7.h;
                if (dl0Var == null) {
                    dl0Var = new dl0(el0Var7);
                    el0Var7.h = dl0Var;
                }
                ok0.f(d, str4, executor, dl0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                al0 al0Var4 = this.p0.d;
                pk0.a(d, true);
            }
            int c4 = this.p0.c();
            if (i2 >= 30) {
                qk0.a(d, c4);
            } else if (i2 >= 29) {
                pk0.b(d, a2h.b(c4));
            }
            BiometricPrompt c5 = ok0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b = trh.b(this.p0.e);
            el0 el0Var8 = this.p0;
            uh2 uh2Var2 = el0Var8.g;
            if (uh2Var2 == null) {
                uh2Var2 = new uh2((byte) 13, false);
                el0Var8.g = uh2Var2;
            }
            CancellationSignal cancellationSignal3 = (CancellationSignal) uh2Var2.b;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = yb1.b();
                uh2Var2.b = cancellationSignal3;
            }
            rk0 rk0Var = new rk0((byte) 0);
            el0 el0Var9 = this.p0;
            s60 s60Var2 = el0Var9.f;
            if (s60Var2 == null) {
                s60Var2 = new s60(new cl0(el0Var9));
                el0Var9.f = s60Var2;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = s60Var2.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = p60.a(s60Var2.c);
                s60Var2.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b == null) {
                    ok0.b(c5, cancellationSignal3, rk0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    ok0.a(c5, b, cancellationSignal3, rk0Var, biometricPrompt$AuthenticationCallback);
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
            this.p0.m = false;
            if (i2 == -1) {
                W(new yk0(null, 1));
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
        el0 el0Var = (el0) new w6b(k()).b(el0.class);
        this.p0 = el0Var;
        hn7 hn7Var = el0Var.p;
        if (hn7Var == null) {
            hn7Var = new hn7();
            el0Var.p = hn7Var;
        }
        hn7Var.d(this, new lk0(this, (byte) 0));
        el0 el0Var2 = this.p0;
        hn7 hn7Var2 = el0Var2.q;
        if (hn7Var2 == null) {
            hn7Var2 = new hn7();
            el0Var2.q = hn7Var2;
        }
        hn7Var2.d(this, new mk0(this, (byte) 0));
        el0 el0Var3 = this.p0;
        hn7 hn7Var3 = el0Var3.r;
        if (hn7Var3 == null) {
            hn7Var3 = new hn7();
            el0Var3.r = hn7Var3;
        }
        hn7Var3.d(this, new tq9(this, (byte) 10));
        el0 el0Var4 = this.p0;
        hn7 hn7Var4 = el0Var4.s;
        if (hn7Var4 == null) {
            hn7Var4 = new hn7();
            el0Var4.s = hn7Var4;
        }
        hn7Var4.d(this, new jt2(this, (byte) 10));
        el0 el0Var5 = this.p0;
        hn7 hn7Var5 = el0Var5.t;
        if (hn7Var5 == null) {
            hn7Var5 = new hn7();
            el0Var5.t = hn7Var5;
        }
        hn7Var5.d(this, new lk0(this, (byte) 1));
        el0 el0Var6 = this.p0;
        hn7 hn7Var6 = el0Var6.v;
        if (hn7Var6 == null) {
            hn7Var6 = new hn7();
            el0Var6.v = hn7Var6;
        }
        hn7Var6.d(this, new mk0(this, (byte) 1));
    }
}
