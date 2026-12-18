package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class u97 extends Handler {
    public boolean a;
    public boolean b;
    public final w97 c;

    public u97(w97 w97Var, Looper looper) {
        super(looper);
        this.c = w97Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (this.a && z) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.a = z3;
        if (this.b && z2) {
            z4 = true;
        }
        this.b = z4;
        if (!hasMessages(1)) {
            sendEmptyMessage(1);
        }
    }

    @Override
    public final void handleMessage(Message message) {
        w97 w97Var;
        boolean z;
        uz5 uz5Var;
        rt rtVar;
        int i;
        v87 v87Var;
        boolean z2;
        ykc ykcVar;
        boolean z3;
        int i2;
        nv8 nv8Var;
        uac uacVar;
        ykc ykcVar2;
        w97 w97Var2 = this.c;
        pb7 pb7Var = w97Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            yv8 yv8Var = w97Var2.s;
            w97Var2.t();
            uac T0 = w97Var2.t.T0();
            w97Var2.t();
            yv8 c = yv8Var.c(T0, w97Var2.t.R0(), w97Var2.s.k);
            w97Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            yv8 b0 = pb7Var.b0(c);
            p97 p97Var = pb7Var.b;
            yv8 a0 = pb7Var.a0(b0);
            ykc ykcVar3 = a0.F;
            uac uacVar2 = a0.j;
            uz5 P = p97Var.P();
            rt rtVar2 = (rt) p97Var.c;
            int i3 = 0;
            while (i3 < P.size()) {
                v87 v87Var2 = (v87) P.get(i3);
                try {
                    if (!p97Var.b0(v87Var2)) {
                        w97Var = w97Var2;
                        z = z5;
                        uz5Var = P;
                        rtVar = rtVar2;
                        i = i3;
                    } else {
                        p97Var.H0();
                        qw2 qw2Var = (qw2) rtVar2.get(v87Var2);
                        qw2Var.getClass();
                        uac uacVar3 = qw2Var.h;
                        p97Var.H0();
                        qw2 qw2Var2 = (qw2) rtVar2.get(v87Var2);
                        qw2Var2.getClass();
                        ykc ykcVar4 = qw2Var2.i;
                        if (z5 && uacVar2.equals(uacVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && ykcVar3.equals(ykcVar4)) {
                            ykcVar = ykcVar4;
                            z3 = z4;
                        } else {
                            ykcVar = ykcVar4;
                            z3 = false;
                        }
                        s01 V = p97Var.V(v87Var2);
                        if (V != null) {
                            i2 = V.d();
                        } else if (!w97Var2.g(v87Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        p97Var.H0();
                        qw2 qw2Var3 = (qw2) rtVar2.get(v87Var2);
                        p97Var.H0();
                        qw2 qw2Var4 = (qw2) rtVar2.get(v87Var2);
                        p97Var.H0();
                        qw2 qw2Var5 = (qw2) rtVar2.get(v87Var2);
                        if (qw2Var5 != null) {
                            nv8Var = qw2Var5.e;
                        } else {
                            nv8Var = null;
                        }
                        w97Var2.t();
                        nv8 a = rff.a(nv8Var, w97Var2.t.q());
                        uz5Var = P;
                        try {
                            u87 u87Var = v87Var2.e;
                            u87Var.getClass();
                            z = z5;
                            v87Var = v87Var2;
                            boolean z7 = z2;
                            w97Var = w97Var2;
                            rtVar = rtVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                u87Var.i(i4, a0, a, z7, z3);
                                if (z7) {
                                    uacVar = uacVar3;
                                } else {
                                    uacVar = uacVar2;
                                }
                                if (z3) {
                                    ykcVar2 = ykcVar;
                                } else {
                                    ykcVar2 = ykcVar3;
                                }
                                p97Var.H0();
                                qw2 qw2Var6 = (qw2) rtVar.get(v87Var);
                                if (qw2Var6 != null) {
                                    qw2Var6.h = uacVar;
                                    qw2Var6.i = ykcVar2;
                                }
                            } catch (DeadObjectException unused) {
                                pb7Var.b.k0(v87Var);
                                i3 = i + 1;
                                z5 = z;
                                rtVar2 = rtVar;
                                P = uz5Var;
                                w97Var2 = w97Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                v0e.h("MediaSessionImpl", "Exception in " + v87Var, e);
                                i3 = i + 1;
                                z5 = z;
                                rtVar2 = rtVar;
                                P = uz5Var;
                                w97Var2 = w97Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            w97Var = w97Var2;
                            z = z5;
                            rtVar = rtVar2;
                            i = i3;
                            v87Var = v87Var2;
                            pb7Var.b.k0(v87Var);
                            i3 = i + 1;
                            z5 = z;
                            rtVar2 = rtVar;
                            P = uz5Var;
                            w97Var2 = w97Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            w97Var = w97Var2;
                            z = z5;
                            rtVar = rtVar2;
                            i = i3;
                            v87Var = v87Var2;
                            v0e.h("MediaSessionImpl", "Exception in " + v87Var, e);
                            i3 = i + 1;
                            z5 = z;
                            rtVar2 = rtVar;
                            P = uz5Var;
                            w97Var2 = w97Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    w97Var = w97Var2;
                    z = z5;
                    uz5Var = P;
                } catch (RemoteException e3) {
                    e = e3;
                    w97Var = w97Var2;
                    z = z5;
                    uz5Var = P;
                }
                i3 = i + 1;
                z5 = z;
                rtVar2 = rtVar;
                P = uz5Var;
                w97Var2 = w97Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        hpd.f(message.what, "Invalid message what=");
    }
}
