package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class b07 extends Handler {
    public boolean a;
    public boolean b;
    public final d07 c;

    public b07(d07 d07Var, Looper looper) {
        super(looper);
        this.c = d07Var;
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
        d07 d07Var;
        boolean z;
        sq5 sq5Var;
        ps psVar;
        int i;
        cz6 cz6Var;
        boolean z2;
        d6c d6cVar;
        boolean z3;
        int i2;
        jj8 jj8Var;
        xvb xvbVar;
        d6c d6cVar2;
        d07 d07Var2 = this.c;
        x17 x17Var = d07Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            uj8 uj8Var = d07Var2.s;
            d07Var2.t();
            xvb T0 = d07Var2.t.T0();
            d07Var2.t();
            uj8 c = uj8Var.c(T0, d07Var2.t.R0(), d07Var2.s.k);
            d07Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            uj8 b0 = x17Var.b0(c);
            wz6 wz6Var = x17Var.b;
            uj8 a0 = x17Var.a0(b0);
            d6c d6cVar3 = a0.F;
            xvb xvbVar2 = a0.j;
            sq5 L = wz6Var.L();
            ps psVar2 = (ps) wz6Var.c;
            int i3 = 0;
            while (i3 < L.size()) {
                cz6 cz6Var2 = (cz6) L.get(i3);
                try {
                    if (!wz6Var.W(cz6Var2)) {
                        d07Var = d07Var2;
                        z = z5;
                        sq5Var = L;
                        psVar = psVar2;
                        i = i3;
                    } else {
                        wz6Var.B0();
                        et2 et2Var = (et2) psVar2.get(cz6Var2);
                        et2Var.getClass();
                        xvb xvbVar3 = et2Var.h;
                        wz6Var.B0();
                        et2 et2Var2 = (et2) psVar2.get(cz6Var2);
                        et2Var2.getClass();
                        d6c d6cVar4 = et2Var2.i;
                        if (z5 && xvbVar2.equals(xvbVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && d6cVar3.equals(d6cVar4)) {
                            d6cVar = d6cVar4;
                            z3 = z4;
                        } else {
                            d6cVar = d6cVar4;
                            z3 = false;
                        }
                        wy0 Q = wz6Var.Q(cz6Var2);
                        if (Q != null) {
                            i2 = Q.d();
                        } else if (!d07Var2.g(cz6Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        wz6Var.B0();
                        et2 et2Var3 = (et2) psVar2.get(cz6Var2);
                        wz6Var.B0();
                        et2 et2Var4 = (et2) psVar2.get(cz6Var2);
                        wz6Var.B0();
                        et2 et2Var5 = (et2) psVar2.get(cz6Var2);
                        if (et2Var5 != null) {
                            jj8Var = et2Var5.e;
                        } else {
                            jj8Var = null;
                        }
                        d07Var2.t();
                        jj8 a = iye.a(jj8Var, d07Var2.t.q());
                        sq5Var = L;
                        try {
                            bz6 bz6Var = cz6Var2.e;
                            bz6Var.getClass();
                            z = z5;
                            cz6Var = cz6Var2;
                            boolean z7 = z2;
                            d07Var = d07Var2;
                            psVar = psVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                bz6Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    xvbVar = xvbVar3;
                                } else {
                                    xvbVar = xvbVar2;
                                }
                                if (z3) {
                                    d6cVar2 = d6cVar;
                                } else {
                                    d6cVar2 = d6cVar3;
                                }
                                wz6Var.B0();
                                et2 et2Var6 = (et2) psVar.get(cz6Var);
                                if (et2Var6 != null) {
                                    et2Var6.h = xvbVar;
                                    et2Var6.i = d6cVar2;
                                }
                            } catch (DeadObjectException unused) {
                                x17Var.b.g0(cz6Var);
                                i3 = i + 1;
                                z5 = z;
                                psVar2 = psVar;
                                L = sq5Var;
                                d07Var2 = d07Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                xjd.g("MediaSessionImpl", "Exception in " + cz6Var, e);
                                i3 = i + 1;
                                z5 = z;
                                psVar2 = psVar;
                                L = sq5Var;
                                d07Var2 = d07Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            d07Var = d07Var2;
                            z = z5;
                            psVar = psVar2;
                            i = i3;
                            cz6Var = cz6Var2;
                            x17Var.b.g0(cz6Var);
                            i3 = i + 1;
                            z5 = z;
                            psVar2 = psVar;
                            L = sq5Var;
                            d07Var2 = d07Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            d07Var = d07Var2;
                            z = z5;
                            psVar = psVar2;
                            i = i3;
                            cz6Var = cz6Var2;
                            xjd.g("MediaSessionImpl", "Exception in " + cz6Var, e);
                            i3 = i + 1;
                            z5 = z;
                            psVar2 = psVar;
                            L = sq5Var;
                            d07Var2 = d07Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    d07Var = d07Var2;
                    z = z5;
                    sq5Var = L;
                } catch (RemoteException e3) {
                    e = e3;
                    d07Var = d07Var2;
                    z = z5;
                    sq5Var = L;
                }
                i3 = i + 1;
                z5 = z;
                psVar2 = psVar;
                L = sq5Var;
                d07Var2 = d07Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        p4d.g(message.what, "Invalid message what=");
    }
}
