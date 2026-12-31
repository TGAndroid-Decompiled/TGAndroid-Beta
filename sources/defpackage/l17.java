package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class l17 extends Handler {
    public boolean a;
    public boolean b;
    public final n17 c;

    public l17(n17 n17Var, Looper looper) {
        super(looper);
        this.c = n17Var;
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
        n17 n17Var;
        boolean z;
        vr5 vr5Var;
        cu cuVar;
        int i;
        l07 l07Var;
        boolean z2;
        t8f t8fVar;
        boolean z3;
        int i2;
        jl8 jl8Var;
        zye zyeVar;
        t8f t8fVar2;
        n17 n17Var2 = this.c;
        i37 i37Var = n17Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            ul8 ul8Var = n17Var2.s;
            n17Var2.t();
            zye T0 = n17Var2.t.T0();
            n17Var2.t();
            ul8 c = ul8Var.c(T0, n17Var2.t.R0(), n17Var2.s.k);
            n17Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            ul8 b0 = i37Var.b0(c);
            oh2 oh2Var = i37Var.b;
            ul8 a0 = i37Var.a0(b0);
            t8f t8fVar3 = a0.F;
            zye zyeVar2 = a0.j;
            vr5 t = oh2Var.t();
            cu cuVar2 = (cu) oh2Var.c;
            int i3 = 0;
            while (i3 < t.size()) {
                l07 l07Var2 = (l07) t.get(i3);
                try {
                    if (!oh2Var.B(l07Var2)) {
                        n17Var = n17Var2;
                        z = z5;
                        vr5Var = t;
                        cuVar = cuVar2;
                        i = i3;
                    } else {
                        oh2Var.O();
                        et2 et2Var = (et2) cuVar2.get(l07Var2);
                        et2Var.getClass();
                        zye zyeVar3 = et2Var.h;
                        oh2Var.O();
                        et2 et2Var2 = (et2) cuVar2.get(l07Var2);
                        et2Var2.getClass();
                        t8f t8fVar4 = et2Var2.i;
                        if (z5 && zyeVar2.equals(zyeVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && t8fVar3.equals(t8fVar4)) {
                            t8fVar = t8fVar4;
                            z3 = z4;
                        } else {
                            t8fVar = t8fVar4;
                            z3 = false;
                        }
                        a01 x = oh2Var.x(l07Var2);
                        if (x != null) {
                            i2 = x.l();
                        } else if (!n17Var2.g(l07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        oh2Var.O();
                        et2 et2Var3 = (et2) cuVar2.get(l07Var2);
                        oh2Var.O();
                        et2 et2Var4 = (et2) cuVar2.get(l07Var2);
                        oh2Var.O();
                        et2 et2Var5 = (et2) cuVar2.get(l07Var2);
                        if (et2Var5 != null) {
                            jl8Var = et2Var5.e;
                        } else {
                            jl8Var = null;
                        }
                        n17Var2.t();
                        jl8 a = z3i.a(jl8Var, n17Var2.t.q());
                        vr5Var = t;
                        try {
                            k07 k07Var = l07Var2.e;
                            k07Var.getClass();
                            z = z5;
                            l07Var = l07Var2;
                            boolean z7 = z2;
                            n17Var = n17Var2;
                            cuVar = cuVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                k07Var.m(i4, a0, a, z7, z3);
                                if (z7) {
                                    zyeVar = zyeVar3;
                                } else {
                                    zyeVar = zyeVar2;
                                }
                                if (z3) {
                                    t8fVar2 = t8fVar;
                                } else {
                                    t8fVar2 = t8fVar3;
                                }
                                oh2Var.O();
                                et2 et2Var6 = (et2) cuVar.get(l07Var);
                                if (et2Var6 != null) {
                                    et2Var6.h = zyeVar;
                                    et2Var6.i = t8fVar2;
                                }
                            } catch (DeadObjectException unused) {
                                i37Var.b.I(l07Var);
                                i3 = i + 1;
                                z5 = z;
                                cuVar2 = cuVar;
                                t = vr5Var;
                                n17Var2 = n17Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                log.h("MediaSessionImpl", "Exception in " + l07Var, e);
                                i3 = i + 1;
                                z5 = z;
                                cuVar2 = cuVar;
                                t = vr5Var;
                                n17Var2 = n17Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            n17Var = n17Var2;
                            z = z5;
                            cuVar = cuVar2;
                            i = i3;
                            l07Var = l07Var2;
                            i37Var.b.I(l07Var);
                            i3 = i + 1;
                            z5 = z;
                            cuVar2 = cuVar;
                            t = vr5Var;
                            n17Var2 = n17Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            n17Var = n17Var2;
                            z = z5;
                            cuVar = cuVar2;
                            i = i3;
                            l07Var = l07Var2;
                            log.h("MediaSessionImpl", "Exception in " + l07Var, e);
                            i3 = i + 1;
                            z5 = z;
                            cuVar2 = cuVar;
                            t = vr5Var;
                            n17Var2 = n17Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    n17Var = n17Var2;
                    z = z5;
                    vr5Var = t;
                } catch (RemoteException e3) {
                    e = e3;
                    n17Var = n17Var2;
                    z = z5;
                    vr5Var = t;
                }
                i3 = i + 1;
                z5 = z;
                cuVar2 = cuVar;
                t = vr5Var;
                n17Var2 = n17Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        scg.f(message.what, "Invalid message what=");
    }
}
