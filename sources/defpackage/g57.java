package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class g57 extends Handler {
    public boolean a;
    public boolean b;
    public final i57 c;

    public g57(i57 i57Var, Looper looper) {
        super(looper);
        this.c = i57Var;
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
        i57 i57Var;
        boolean z;
        lv5 lv5Var;
        pt ptVar;
        int i;
        g47 g47Var;
        boolean z2;
        dfc dfcVar;
        boolean z3;
        int i2;
        mq8 mq8Var;
        y4c y4cVar;
        dfc dfcVar2;
        i57 i57Var2 = this.c;
        c77 c77Var = i57Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            xq8 xq8Var = i57Var2.s;
            i57Var2.t();
            y4c T0 = i57Var2.t.T0();
            i57Var2.t();
            xq8 c = xq8Var.c(T0, i57Var2.t.R0(), i57Var2.s.k);
            i57Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            xq8 b0 = c77Var.b0(c);
            b57 b57Var = c77Var.b;
            xq8 a0 = c77Var.a0(b0);
            dfc dfcVar3 = a0.F;
            y4c y4cVar2 = a0.j;
            lv5 M = b57Var.M();
            pt ptVar2 = (pt) b57Var.c;
            int i3 = 0;
            while (i3 < M.size()) {
                g47 g47Var2 = (g47) M.get(i3);
                try {
                    if (!b57Var.Z(g47Var2)) {
                        i57Var = i57Var2;
                        z = z5;
                        lv5Var = M;
                        ptVar = ptVar2;
                        i = i3;
                    } else {
                        b57Var.C0();
                        iv2 iv2Var = (iv2) ptVar2.get(g47Var2);
                        iv2Var.getClass();
                        y4c y4cVar3 = iv2Var.h;
                        b57Var.C0();
                        iv2 iv2Var2 = (iv2) ptVar2.get(g47Var2);
                        iv2Var2.getClass();
                        dfc dfcVar4 = iv2Var2.i;
                        if (z5 && y4cVar2.equals(y4cVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && dfcVar3.equals(dfcVar4)) {
                            dfcVar = dfcVar4;
                            z3 = z4;
                        } else {
                            dfcVar = dfcVar4;
                            z3 = false;
                        }
                        a01 S = b57Var.S(g47Var2);
                        if (S != null) {
                            i2 = S.d();
                        } else if (!i57Var2.g(g47Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        b57Var.C0();
                        iv2 iv2Var3 = (iv2) ptVar2.get(g47Var2);
                        b57Var.C0();
                        iv2 iv2Var4 = (iv2) ptVar2.get(g47Var2);
                        b57Var.C0();
                        iv2 iv2Var5 = (iv2) ptVar2.get(g47Var2);
                        if (iv2Var5 != null) {
                            mq8Var = iv2Var5.e;
                        } else {
                            mq8Var = null;
                        }
                        i57Var2.t();
                        mq8 a = e8f.a(mq8Var, i57Var2.t.q());
                        lv5Var = M;
                        try {
                            f47 f47Var = g47Var2.e;
                            f47Var.getClass();
                            z = z5;
                            g47Var = g47Var2;
                            boolean z7 = z2;
                            i57Var = i57Var2;
                            ptVar = ptVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                f47Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    y4cVar = y4cVar3;
                                } else {
                                    y4cVar = y4cVar2;
                                }
                                if (z3) {
                                    dfcVar2 = dfcVar;
                                } else {
                                    dfcVar2 = dfcVar3;
                                }
                                b57Var.C0();
                                iv2 iv2Var6 = (iv2) ptVar.get(g47Var);
                                if (iv2Var6 != null) {
                                    iv2Var6.h = y4cVar;
                                    iv2Var6.i = dfcVar2;
                                }
                            } catch (DeadObjectException unused) {
                                c77Var.b.i0(g47Var);
                                i3 = i + 1;
                                z5 = z;
                                ptVar2 = ptVar;
                                M = lv5Var;
                                i57Var2 = i57Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                rtd.g("MediaSessionImpl", "Exception in " + g47Var, e);
                                i3 = i + 1;
                                z5 = z;
                                ptVar2 = ptVar;
                                M = lv5Var;
                                i57Var2 = i57Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            i57Var = i57Var2;
                            z = z5;
                            ptVar = ptVar2;
                            i = i3;
                            g47Var = g47Var2;
                            c77Var.b.i0(g47Var);
                            i3 = i + 1;
                            z5 = z;
                            ptVar2 = ptVar;
                            M = lv5Var;
                            i57Var2 = i57Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            i57Var = i57Var2;
                            z = z5;
                            ptVar = ptVar2;
                            i = i3;
                            g47Var = g47Var2;
                            rtd.g("MediaSessionImpl", "Exception in " + g47Var, e);
                            i3 = i + 1;
                            z5 = z;
                            ptVar2 = ptVar;
                            M = lv5Var;
                            i57Var2 = i57Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    i57Var = i57Var2;
                    z = z5;
                    lv5Var = M;
                } catch (RemoteException e3) {
                    e = e3;
                    i57Var = i57Var2;
                    z = z5;
                    lv5Var = M;
                }
                i3 = i + 1;
                z5 = z;
                ptVar2 = ptVar;
                M = lv5Var;
                i57Var2 = i57Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        hed.d(message.what, "Invalid message what=");
    }
}
