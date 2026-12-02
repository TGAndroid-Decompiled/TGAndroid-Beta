package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class t17 extends Handler {
    public boolean a;
    public boolean b;
    public final v17 c;

    public t17(v17 v17Var, Looper looper) {
        super(looper);
        this.c = v17Var;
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
        v17 v17Var;
        boolean z;
        js5 js5Var;
        bt btVar;
        int i;
        u07 u07Var;
        boolean z2;
        d8c d8cVar;
        boolean z3;
        int i2;
        fl8 fl8Var;
        xxb xxbVar;
        d8c d8cVar2;
        v17 v17Var2 = this.c;
        p37 p37Var = v17Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            ql8 ql8Var = v17Var2.s;
            v17Var2.t();
            xxb T0 = v17Var2.t.T0();
            v17Var2.t();
            ql8 c = ql8Var.c(T0, v17Var2.t.R0(), v17Var2.s.k);
            v17Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            ql8 b0 = p37Var.b0(c);
            o17 o17Var = p37Var.b;
            ql8 a0 = p37Var.a0(b0);
            d8c d8cVar3 = a0.F;
            xxb xxbVar2 = a0.j;
            js5 M = o17Var.M();
            bt btVar2 = (bt) o17Var.c;
            int i3 = 0;
            while (i3 < M.size()) {
                u07 u07Var2 = (u07) M.get(i3);
                try {
                    if (!o17Var.Y(u07Var2)) {
                        v17Var = v17Var2;
                        z = z5;
                        js5Var = M;
                        btVar = btVar2;
                        i = i3;
                    } else {
                        o17Var.F0();
                        pu2 pu2Var = (pu2) btVar2.get(u07Var2);
                        pu2Var.getClass();
                        xxb xxbVar3 = pu2Var.h;
                        o17Var.F0();
                        pu2 pu2Var2 = (pu2) btVar2.get(u07Var2);
                        pu2Var2.getClass();
                        d8c d8cVar4 = pu2Var2.i;
                        if (z5 && xxbVar2.equals(xxbVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && d8cVar3.equals(d8cVar4)) {
                            d8cVar = d8cVar4;
                            z3 = z4;
                        } else {
                            d8cVar = d8cVar4;
                            z3 = false;
                        }
                        tz0 S = o17Var.S(u07Var2);
                        if (S != null) {
                            i2 = S.d();
                        } else if (!v17Var2.g(u07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        o17Var.F0();
                        pu2 pu2Var3 = (pu2) btVar2.get(u07Var2);
                        o17Var.F0();
                        pu2 pu2Var4 = (pu2) btVar2.get(u07Var2);
                        o17Var.F0();
                        pu2 pu2Var5 = (pu2) btVar2.get(u07Var2);
                        if (pu2Var5 != null) {
                            fl8Var = pu2Var5.e;
                        } else {
                            fl8Var = null;
                        }
                        v17Var2.t();
                        fl8 a = k0f.a(fl8Var, v17Var2.t.q());
                        js5Var = M;
                        try {
                            t07 t07Var = u07Var2.e;
                            t07Var.getClass();
                            z = z5;
                            u07Var = u07Var2;
                            boolean z7 = z2;
                            v17Var = v17Var2;
                            btVar = btVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                t07Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    xxbVar = xxbVar3;
                                } else {
                                    xxbVar = xxbVar2;
                                }
                                if (z3) {
                                    d8cVar2 = d8cVar;
                                } else {
                                    d8cVar2 = d8cVar3;
                                }
                                o17Var.F0();
                                pu2 pu2Var6 = (pu2) btVar.get(u07Var);
                                if (pu2Var6 != null) {
                                    pu2Var6.h = xxbVar;
                                    pu2Var6.i = d8cVar2;
                                }
                            } catch (DeadObjectException unused) {
                                p37Var.b.k0(u07Var);
                                i3 = i + 1;
                                z5 = z;
                                btVar2 = btVar;
                                M = js5Var;
                                v17Var2 = v17Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                bmd.g("MediaSessionImpl", "Exception in " + u07Var, e);
                                i3 = i + 1;
                                z5 = z;
                                btVar2 = btVar;
                                M = js5Var;
                                v17Var2 = v17Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            v17Var = v17Var2;
                            z = z5;
                            btVar = btVar2;
                            i = i3;
                            u07Var = u07Var2;
                            p37Var.b.k0(u07Var);
                            i3 = i + 1;
                            z5 = z;
                            btVar2 = btVar;
                            M = js5Var;
                            v17Var2 = v17Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            v17Var = v17Var2;
                            z = z5;
                            btVar = btVar2;
                            i = i3;
                            u07Var = u07Var2;
                            bmd.g("MediaSessionImpl", "Exception in " + u07Var, e);
                            i3 = i + 1;
                            z5 = z;
                            btVar2 = btVar;
                            M = js5Var;
                            v17Var2 = v17Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    v17Var = v17Var2;
                    z = z5;
                    js5Var = M;
                } catch (RemoteException e3) {
                    e = e3;
                    v17Var = v17Var2;
                    z = z5;
                    js5Var = M;
                }
                i3 = i + 1;
                z5 = z;
                btVar2 = btVar;
                M = js5Var;
                v17Var2 = v17Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        h7d.g(message.what, "Invalid message what=");
    }
}
