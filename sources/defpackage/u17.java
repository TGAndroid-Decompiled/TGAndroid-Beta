package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class u17 extends Handler {
    public boolean a;
    public boolean b;
    public final w17 c;

    public u17(w17 w17Var, Looper looper) {
        super(looper);
        this.c = w17Var;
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
        w17 w17Var;
        boolean z;
        ks5 ks5Var;
        ct ctVar;
        int i;
        u07 u07Var;
        boolean z2;
        d8c d8cVar;
        boolean z3;
        int i2;
        fl8 fl8Var;
        wxb wxbVar;
        d8c d8cVar2;
        w17 w17Var2 = this.c;
        q37 q37Var = w17Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            ql8 ql8Var = w17Var2.s;
            w17Var2.t();
            wxb T0 = w17Var2.t.T0();
            w17Var2.t();
            ql8 c = ql8Var.c(T0, w17Var2.t.R0(), w17Var2.s.k);
            w17Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            ql8 b0 = q37Var.b0(c);
            p17 p17Var = q37Var.b;
            ql8 a0 = q37Var.a0(b0);
            d8c d8cVar3 = a0.F;
            wxb wxbVar2 = a0.j;
            ks5 M = p17Var.M();
            ct ctVar2 = (ct) p17Var.c;
            int i3 = 0;
            while (i3 < M.size()) {
                u07 u07Var2 = (u07) M.get(i3);
                try {
                    if (!p17Var.Y(u07Var2)) {
                        w17Var = w17Var2;
                        z = z5;
                        ks5Var = M;
                        ctVar = ctVar2;
                        i = i3;
                    } else {
                        p17Var.F0();
                        qu2 qu2Var = (qu2) ctVar2.get(u07Var2);
                        qu2Var.getClass();
                        wxb wxbVar3 = qu2Var.h;
                        p17Var.F0();
                        qu2 qu2Var2 = (qu2) ctVar2.get(u07Var2);
                        qu2Var2.getClass();
                        d8c d8cVar4 = qu2Var2.i;
                        if (z5 && wxbVar2.equals(wxbVar3)) {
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
                        uz0 S = p17Var.S(u07Var2);
                        if (S != null) {
                            i2 = S.d();
                        } else if (!w17Var2.g(u07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        p17Var.F0();
                        qu2 qu2Var3 = (qu2) ctVar2.get(u07Var2);
                        p17Var.F0();
                        qu2 qu2Var4 = (qu2) ctVar2.get(u07Var2);
                        p17Var.F0();
                        qu2 qu2Var5 = (qu2) ctVar2.get(u07Var2);
                        if (qu2Var5 != null) {
                            fl8Var = qu2Var5.e;
                        } else {
                            fl8Var = null;
                        }
                        w17Var2.t();
                        fl8 a = j0f.a(fl8Var, w17Var2.t.q());
                        ks5Var = M;
                        try {
                            t07 t07Var = u07Var2.e;
                            t07Var.getClass();
                            z = z5;
                            u07Var = u07Var2;
                            boolean z7 = z2;
                            w17Var = w17Var2;
                            ctVar = ctVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                t07Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    wxbVar = wxbVar3;
                                } else {
                                    wxbVar = wxbVar2;
                                }
                                if (z3) {
                                    d8cVar2 = d8cVar;
                                } else {
                                    d8cVar2 = d8cVar3;
                                }
                                p17Var.F0();
                                qu2 qu2Var6 = (qu2) ctVar.get(u07Var);
                                if (qu2Var6 != null) {
                                    qu2Var6.h = wxbVar;
                                    qu2Var6.i = d8cVar2;
                                }
                            } catch (DeadObjectException unused) {
                                q37Var.b.k0(u07Var);
                                i3 = i + 1;
                                z5 = z;
                                ctVar2 = ctVar;
                                M = ks5Var;
                                w17Var2 = w17Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                amd.g("MediaSessionImpl", "Exception in " + u07Var, e);
                                i3 = i + 1;
                                z5 = z;
                                ctVar2 = ctVar;
                                M = ks5Var;
                                w17Var2 = w17Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            w17Var = w17Var2;
                            z = z5;
                            ctVar = ctVar2;
                            i = i3;
                            u07Var = u07Var2;
                            q37Var.b.k0(u07Var);
                            i3 = i + 1;
                            z5 = z;
                            ctVar2 = ctVar;
                            M = ks5Var;
                            w17Var2 = w17Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            w17Var = w17Var2;
                            z = z5;
                            ctVar = ctVar2;
                            i = i3;
                            u07Var = u07Var2;
                            amd.g("MediaSessionImpl", "Exception in " + u07Var, e);
                            i3 = i + 1;
                            z5 = z;
                            ctVar2 = ctVar;
                            M = ks5Var;
                            w17Var2 = w17Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    w17Var = w17Var2;
                    z = z5;
                    ks5Var = M;
                } catch (RemoteException e3) {
                    e = e3;
                    w17Var = w17Var2;
                    z = z5;
                    ks5Var = M;
                }
                i3 = i + 1;
                z5 = z;
                ctVar2 = ctVar;
                M = ks5Var;
                w17Var2 = w17Var;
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
