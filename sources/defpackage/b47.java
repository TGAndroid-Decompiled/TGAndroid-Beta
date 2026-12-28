package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class b47 extends Handler {
    public boolean a;
    public boolean b;
    public final d47 c;

    public b47(d47 d47Var, Looper looper) {
        super(looper);
        this.c = d47Var;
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
        d47 d47Var;
        boolean z;
        dv5 dv5Var;
        bu buVar;
        int i;
        c37 c37Var;
        boolean z2;
        ixe ixeVar;
        boolean z3;
        int i2;
        lo8 lo8Var;
        cne cneVar;
        ixe ixeVar2;
        d47 d47Var2 = this.c;
        x57 x57Var = d47Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            wo8 wo8Var = d47Var2.s;
            d47Var2.t();
            cne T0 = d47Var2.t.T0();
            d47Var2.t();
            wo8 c = wo8Var.c(T0, d47Var2.t.R0(), d47Var2.s.k);
            d47Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            wo8 b0 = x57Var.b0(c);
            bl2 bl2Var = x57Var.b;
            wo8 a0 = x57Var.a0(b0);
            ixe ixeVar3 = a0.F;
            cne cneVar2 = a0.j;
            dv5 t = bl2Var.t();
            bu buVar2 = (bu) bl2Var.c;
            int i3 = 0;
            while (i3 < t.size()) {
                c37 c37Var2 = (c37) t.get(i3);
                try {
                    if (!bl2Var.B(c37Var2)) {
                        d47Var = d47Var2;
                        z = z5;
                        dv5Var = t;
                        buVar = buVar2;
                        i = i3;
                    } else {
                        bl2Var.K();
                        tu2 tu2Var = (tu2) buVar2.get(c37Var2);
                        tu2Var.getClass();
                        cne cneVar3 = tu2Var.h;
                        bl2Var.K();
                        tu2 tu2Var2 = (tu2) buVar2.get(c37Var2);
                        tu2Var2.getClass();
                        ixe ixeVar4 = tu2Var2.i;
                        if (z5 && cneVar2.equals(cneVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && ixeVar3.equals(ixeVar4)) {
                            ixeVar = ixeVar4;
                            z3 = z4;
                        } else {
                            ixeVar = ixeVar4;
                            z3 = false;
                        }
                        l01 x = bl2Var.x(c37Var2);
                        if (x != null) {
                            i2 = x.l();
                        } else if (!d47Var2.g(c37Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        bl2Var.K();
                        tu2 tu2Var3 = (tu2) buVar2.get(c37Var2);
                        bl2Var.K();
                        tu2 tu2Var4 = (tu2) buVar2.get(c37Var2);
                        bl2Var.K();
                        tu2 tu2Var5 = (tu2) buVar2.get(c37Var2);
                        if (tu2Var5 != null) {
                            lo8Var = tu2Var5.e;
                        } else {
                            lo8Var = null;
                        }
                        d47Var2.t();
                        lo8 a = dsh.a(lo8Var, d47Var2.t.q());
                        dv5Var = t;
                        try {
                            b37 b37Var = c37Var2.e;
                            b37Var.getClass();
                            z = z5;
                            c37Var = c37Var2;
                            boolean z7 = z2;
                            d47Var = d47Var2;
                            buVar = buVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                b37Var.n(i4, a0, a, z7, z3);
                                if (z7) {
                                    cneVar = cneVar3;
                                } else {
                                    cneVar = cneVar2;
                                }
                                if (z3) {
                                    ixeVar2 = ixeVar;
                                } else {
                                    ixeVar2 = ixeVar3;
                                }
                                bl2Var.K();
                                tu2 tu2Var6 = (tu2) buVar.get(c37Var);
                                if (tu2Var6 != null) {
                                    tu2Var6.h = cneVar;
                                    tu2Var6.i = ixeVar2;
                                }
                            } catch (DeadObjectException unused) {
                                x57Var.b.H(c37Var);
                                i3 = i + 1;
                                z5 = z;
                                buVar2 = buVar;
                                t = dv5Var;
                                d47Var2 = d47Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                cdg.h("MediaSessionImpl", "Exception in " + c37Var, e);
                                i3 = i + 1;
                                z5 = z;
                                buVar2 = buVar;
                                t = dv5Var;
                                d47Var2 = d47Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            d47Var = d47Var2;
                            z = z5;
                            buVar = buVar2;
                            i = i3;
                            c37Var = c37Var2;
                            x57Var.b.H(c37Var);
                            i3 = i + 1;
                            z5 = z;
                            buVar2 = buVar;
                            t = dv5Var;
                            d47Var2 = d47Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            d47Var = d47Var2;
                            z = z5;
                            buVar = buVar2;
                            i = i3;
                            c37Var = c37Var2;
                            cdg.h("MediaSessionImpl", "Exception in " + c37Var, e);
                            i3 = i + 1;
                            z5 = z;
                            buVar2 = buVar;
                            t = dv5Var;
                            d47Var2 = d47Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    d47Var = d47Var2;
                    z = z5;
                    dv5Var = t;
                } catch (RemoteException e3) {
                    e = e3;
                    d47Var = d47Var2;
                    z = z5;
                    dv5Var = t;
                }
                i3 = i + 1;
                z5 = z;
                buVar2 = buVar;
                t = dv5Var;
                d47Var2 = d47Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        i1g.f(message.what, "Invalid message what=");
    }
}
