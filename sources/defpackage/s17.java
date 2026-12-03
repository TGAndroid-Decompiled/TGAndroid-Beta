package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class s17 extends Handler {
    public boolean a;
    public boolean b;
    public final u17 c;

    public s17(u17 u17Var, Looper looper) {
        super(looper);
        this.c = u17Var;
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
        u17 u17Var;
        boolean z;
        is5 is5Var;
        bt btVar;
        int i;
        t07 t07Var;
        boolean z2;
        c8c c8cVar;
        boolean z3;
        int i2;
        el8 el8Var;
        wxb wxbVar;
        c8c c8cVar2;
        u17 u17Var2 = this.c;
        o37 o37Var = u17Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            pl8 pl8Var = u17Var2.s;
            u17Var2.t();
            wxb T0 = u17Var2.t.T0();
            u17Var2.t();
            pl8 c = pl8Var.c(T0, u17Var2.t.R0(), u17Var2.s.k);
            u17Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            pl8 b0 = o37Var.b0(c);
            n17 n17Var = o37Var.b;
            pl8 a0 = o37Var.a0(b0);
            c8c c8cVar3 = a0.F;
            wxb wxbVar2 = a0.j;
            is5 M = n17Var.M();
            bt btVar2 = (bt) n17Var.c;
            int i3 = 0;
            while (i3 < M.size()) {
                t07 t07Var2 = (t07) M.get(i3);
                try {
                    if (!n17Var.Y(t07Var2)) {
                        u17Var = u17Var2;
                        z = z5;
                        is5Var = M;
                        btVar = btVar2;
                        i = i3;
                    } else {
                        n17Var.F0();
                        pu2 pu2Var = (pu2) btVar2.get(t07Var2);
                        pu2Var.getClass();
                        wxb wxbVar3 = pu2Var.h;
                        n17Var.F0();
                        pu2 pu2Var2 = (pu2) btVar2.get(t07Var2);
                        pu2Var2.getClass();
                        c8c c8cVar4 = pu2Var2.i;
                        if (z5 && wxbVar2.equals(wxbVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && c8cVar3.equals(c8cVar4)) {
                            c8cVar = c8cVar4;
                            z3 = z4;
                        } else {
                            c8cVar = c8cVar4;
                            z3 = false;
                        }
                        tz0 S = n17Var.S(t07Var2);
                        if (S != null) {
                            i2 = S.d();
                        } else if (!u17Var2.g(t07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        n17Var.F0();
                        pu2 pu2Var3 = (pu2) btVar2.get(t07Var2);
                        n17Var.F0();
                        pu2 pu2Var4 = (pu2) btVar2.get(t07Var2);
                        n17Var.F0();
                        pu2 pu2Var5 = (pu2) btVar2.get(t07Var2);
                        if (pu2Var5 != null) {
                            el8Var = pu2Var5.e;
                        } else {
                            el8Var = null;
                        }
                        u17Var2.t();
                        el8 a = j0f.a(el8Var, u17Var2.t.q());
                        is5Var = M;
                        try {
                            s07 s07Var = t07Var2.e;
                            s07Var.getClass();
                            z = z5;
                            t07Var = t07Var2;
                            boolean z7 = z2;
                            u17Var = u17Var2;
                            btVar = btVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                s07Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    wxbVar = wxbVar3;
                                } else {
                                    wxbVar = wxbVar2;
                                }
                                if (z3) {
                                    c8cVar2 = c8cVar;
                                } else {
                                    c8cVar2 = c8cVar3;
                                }
                                n17Var.F0();
                                pu2 pu2Var6 = (pu2) btVar.get(t07Var);
                                if (pu2Var6 != null) {
                                    pu2Var6.h = wxbVar;
                                    pu2Var6.i = c8cVar2;
                                }
                            } catch (DeadObjectException unused) {
                                o37Var.b.k0(t07Var);
                                i3 = i + 1;
                                z5 = z;
                                btVar2 = btVar;
                                M = is5Var;
                                u17Var2 = u17Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                amd.g("MediaSessionImpl", "Exception in " + t07Var, e);
                                i3 = i + 1;
                                z5 = z;
                                btVar2 = btVar;
                                M = is5Var;
                                u17Var2 = u17Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            u17Var = u17Var2;
                            z = z5;
                            btVar = btVar2;
                            i = i3;
                            t07Var = t07Var2;
                            o37Var.b.k0(t07Var);
                            i3 = i + 1;
                            z5 = z;
                            btVar2 = btVar;
                            M = is5Var;
                            u17Var2 = u17Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            u17Var = u17Var2;
                            z = z5;
                            btVar = btVar2;
                            i = i3;
                            t07Var = t07Var2;
                            amd.g("MediaSessionImpl", "Exception in " + t07Var, e);
                            i3 = i + 1;
                            z5 = z;
                            btVar2 = btVar;
                            M = is5Var;
                            u17Var2 = u17Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    u17Var = u17Var2;
                    z = z5;
                    is5Var = M;
                } catch (RemoteException e3) {
                    e = e3;
                    u17Var = u17Var2;
                    z = z5;
                    is5Var = M;
                }
                i3 = i + 1;
                z5 = z;
                btVar2 = btVar;
                M = is5Var;
                u17Var2 = u17Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        g7d.g(message.what, "Invalid message what=");
    }
}
