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
public class kk0 extends et4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public vk0 m0;

    @Override
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && c6e.b(this.m0.c())) {
            vk0 vk0Var = this.m0;
            vk0Var.o = true;
            this.l0.postDelayed(new jk0(vk0Var, (byte) 2), 250L);
        }
    }

    @Override
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT < 29 && !this.m0.m) {
            ht4 k = k();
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
                    V(10, wye.a(n(), 10));
                }
            }
            vk0 vk0Var = this.m0;
            a57 a57Var = vk0Var.g;
            if (a57Var == null) {
                a57Var = new a57((byte) 12, false);
                vk0Var.g = a57Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) a57Var.b;
            if (cancellationSignal != null) {
                try {
                    hc1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                a57Var.b = null;
            }
            t41 t41Var = (t41) a57Var.c;
            if (t41Var != null) {
                try {
                    t41Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                a57Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            te0 te0Var = new te0(p());
            te0Var.h(this);
            te0Var.e(true, true);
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
            hu4 p = p();
            vl4 vl4Var = (vl4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (vl4Var != null) {
                if (vl4Var.t()) {
                    vl4Var.O(false);
                    return;
                }
                te0 te0Var = new te0(p);
                te0Var.h(vl4Var);
                te0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        if (Build.VERSION.SDK_INT <= 28 && c6e.b(this.m0.c())) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ht4 k = k();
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
            if (n == null || n.getPackageManager() == null || !u48.a(n.getPackageManager())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T() {
        String str;
        ht4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = t46.a(k);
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
            executor.execute(new dx4(this, pk0Var, false, (byte) 3));
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(2131689578);
        }
        this.m0.d(2);
        vk0 vk0Var = this.m0;
        hr7 hr7Var = vk0Var.y;
        if (hr7Var == null) {
            hr7Var = new hr7();
            vk0Var.y = hr7Var;
        }
        vk0.f(hr7Var, charSequence);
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
            ue3 ue3Var = null;
            if (S()) {
                Context applicationContext = K().getApplicationContext();
                FingerprintManager c = xl4.c(applicationContext);
                if (c != null && xl4.e(c)) {
                    FingerprintManager c2 = xl4.c(applicationContext);
                    if (c2 != null && xl4.d(c2)) {
                        i = 0;
                    } else {
                        i = 11;
                    }
                } else {
                    i = 12;
                }
                if (i != 0) {
                    U(i, wye.a(applicationContext, i));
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
                    vl4 vl4Var = new vl4();
                    hu4 p = p();
                    vl4Var.y0 = false;
                    vl4Var.z0 = true;
                    te0 te0Var = new te0(p);
                    te0Var.o = true;
                    te0Var.f(0, vl4Var, "androidx.biometric.FingerprintDialogFragment");
                    te0Var.e(false, true);
                    vk0 vk0Var2 = this.m0;
                    vk0Var2.j = (byte) 0;
                    qk0 qk0Var = vk0Var2.e;
                    if (qk0Var != null) {
                        Cipher cipher = qk0Var.b;
                        if (cipher != null) {
                            ue3Var = new ue3(cipher);
                        } else {
                            Signature signature = qk0Var.a;
                            if (signature != null) {
                                ue3Var = new ue3(signature);
                            } else {
                                Mac mac = qk0Var.c;
                                if (mac != null) {
                                    ue3Var = new ue3(mac);
                                } else if (Build.VERSION.SDK_INT >= 30 && qk0Var.d != null) {
                                    Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                }
                            }
                        }
                    }
                    vk0 vk0Var3 = this.m0;
                    a57 a57Var = vk0Var3.g;
                    if (a57Var == null) {
                        a57Var = new a57((byte) 12, false);
                        vk0Var3.g = a57Var;
                    }
                    t41 t41Var = (t41) a57Var.c;
                    if (t41Var == null) {
                        t41Var = new t41((byte) 1);
                        a57Var.c = t41Var;
                    }
                    vk0 vk0Var4 = this.m0;
                    e60 e60Var = vk0Var4.f;
                    if (e60Var == null) {
                        e60Var = new e60(new tk0(vk0Var4));
                        vk0Var4.f = e60Var;
                    }
                    mnd mndVar = e60Var.b;
                    if (mndVar == null) {
                        mndVar = new mnd(e60Var, (byte) 8);
                        e60Var.b = mndVar;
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
                        FingerprintManager c3 = xl4.c(applicationContext);
                        if (c3 != null) {
                            xl4.a(c3, xl4.g(ue3Var), cancellationSignal, new wl4(mndVar));
                            return;
                        }
                        return;
                    } catch (NullPointerException e) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                        U(1, wye.a(applicationContext, 1));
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
                gk0.b(d, c6e.b(c4));
            }
            BiometricPrompt c5 = fk0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b = jue.b(this.m0.e);
            vk0 vk0Var8 = this.m0;
            a57 a57Var2 = vk0Var8.g;
            if (a57Var2 == null) {
                a57Var2 = new a57((byte) 12, false);
                vk0Var8.g = a57Var2;
            }
            CancellationSignal cancellationSignal3 = (CancellationSignal) a57Var2.b;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = hc1.b();
                a57Var2.b = cancellationSignal3;
            }
            ik0 ik0Var = new ik0((byte) 0);
            vk0 vk0Var9 = this.m0;
            e60 e60Var2 = vk0Var9.f;
            if (e60Var2 == null) {
                e60Var2 = new e60(new tk0(vk0Var9));
                vk0Var9.f = e60Var2;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = e60Var2.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = b60.a(e60Var2.c);
                e60Var2.a = biometricPrompt$AuthenticationCallback;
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
        vk0 vk0Var = (vk0) new wh8(k()).p0(vk0.class);
        this.m0 = vk0Var;
        hr7 hr7Var = vk0Var.p;
        if (hr7Var == null) {
            hr7Var = new hr7();
            vk0Var.p = hr7Var;
        }
        hr7Var.d(this, new ck0(this, (byte) 0));
        vk0 vk0Var2 = this.m0;
        hr7 hr7Var2 = vk0Var2.q;
        if (hr7Var2 == null) {
            hr7Var2 = new hr7();
            vk0Var2.q = hr7Var2;
        }
        hr7Var2.d(this, new dk0(this, (byte) 0));
        vk0 vk0Var3 = this.m0;
        hr7 hr7Var3 = vk0Var3.r;
        if (hr7Var3 == null) {
            hr7Var3 = new hr7();
            vk0Var3.r = hr7Var3;
        }
        hr7Var3.d(this, new mnd(this, (byte) 10));
        vk0 vk0Var4 = this.m0;
        hr7 hr7Var4 = vk0Var4.s;
        if (hr7Var4 == null) {
            hr7Var4 = new hr7();
            vk0Var4.s = hr7Var4;
        }
        hr7Var4.d(this, new vx9(this, (byte) 11));
        vk0 vk0Var5 = this.m0;
        hr7 hr7Var5 = vk0Var5.t;
        if (hr7Var5 == null) {
            hr7Var5 = new hr7();
            vk0Var5.t = hr7Var5;
        }
        hr7Var5.d(this, new ck0(this, (byte) 1));
        vk0 vk0Var6 = this.m0;
        hr7 hr7Var6 = vk0Var6.v;
        if (hr7Var6 == null) {
            hr7Var6 = new hr7();
            vk0Var6.v = hr7Var6;
        }
        hr7Var6.d(this, new dk0(this, (byte) 1));
    }
}
