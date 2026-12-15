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
        yu5 yu5Var;
        pt ptVar;
        int i;
        a37 a37Var;
        boolean z2;
        lcc lccVar;
        boolean z3;
        int i2;
        to8 to8Var;
        h2c h2cVar;
        lcc lccVar2;
        d47 d47Var2 = this.c;
        w57 w57Var = d47Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            ep8 ep8Var = d47Var2.s;
            d47Var2.t();
            h2c T0 = d47Var2.t.T0();
            d47Var2.t();
            ep8 c = ep8Var.c(T0, d47Var2.t.R0(), d47Var2.s.k);
            d47Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            ep8 b0 = w57Var.b0(c);
            v37 v37Var = w57Var.b;
            ep8 a0 = w57Var.a0(b0);
            lcc lccVar3 = a0.F;
            h2c h2cVar2 = a0.j;
            yu5 L = v37Var.L();
            pt ptVar2 = (pt) v37Var.c;
            int i3 = 0;
            while (i3 < L.size()) {
                a37 a37Var2 = (a37) L.get(i3);
                try {
                    if (!v37Var.X(a37Var2)) {
                        d47Var = d47Var2;
                        z = z5;
                        yu5Var = L;
                        ptVar = ptVar2;
                        i = i3;
                    } else {
                        v37Var.y0();
                        kv2 kv2Var = (kv2) ptVar2.get(a37Var2);
                        kv2Var.getClass();
                        h2c h2cVar3 = kv2Var.h;
                        v37Var.y0();
                        kv2 kv2Var2 = (kv2) ptVar2.get(a37Var2);
                        kv2Var2.getClass();
                        lcc lccVar4 = kv2Var2.i;
                        if (z5 && h2cVar2.equals(h2cVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && lccVar3.equals(lccVar4)) {
                            lccVar = lccVar4;
                            z3 = z4;
                        } else {
                            lccVar = lccVar4;
                            z3 = false;
                        }
                        e01 Q = v37Var.Q(a37Var2);
                        if (Q != null) {
                            i2 = Q.d();
                        } else if (!d47Var2.g(a37Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        v37Var.y0();
                        kv2 kv2Var3 = (kv2) ptVar2.get(a37Var2);
                        v37Var.y0();
                        kv2 kv2Var4 = (kv2) ptVar2.get(a37Var2);
                        v37Var.y0();
                        kv2 kv2Var5 = (kv2) ptVar2.get(a37Var2);
                        if (kv2Var5 != null) {
                            to8Var = kv2Var5.e;
                        } else {
                            to8Var = null;
                        }
                        d47Var2.t();
                        to8 a = w4f.a(to8Var, d47Var2.t.q());
                        yu5Var = L;
                        try {
                            z27 z27Var = a37Var2.e;
                            z27Var.getClass();
                            z = z5;
                            a37Var = a37Var2;
                            boolean z7 = z2;
                            d47Var = d47Var2;
                            ptVar = ptVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                z27Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    h2cVar = h2cVar3;
                                } else {
                                    h2cVar = h2cVar2;
                                }
                                if (z3) {
                                    lccVar2 = lccVar;
                                } else {
                                    lccVar2 = lccVar3;
                                }
                                v37Var.y0();
                                kv2 kv2Var6 = (kv2) ptVar.get(a37Var);
                                if (kv2Var6 != null) {
                                    kv2Var6.h = h2cVar;
                                    kv2Var6.i = lccVar2;
                                }
                            } catch (DeadObjectException unused) {
                                w57Var.b.g0(a37Var);
                                i3 = i + 1;
                                z5 = z;
                                ptVar2 = ptVar;
                                L = yu5Var;
                                d47Var2 = d47Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                jqd.g("MediaSessionImpl", "Exception in " + a37Var, e);
                                i3 = i + 1;
                                z5 = z;
                                ptVar2 = ptVar;
                                L = yu5Var;
                                d47Var2 = d47Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            d47Var = d47Var2;
                            z = z5;
                            ptVar = ptVar2;
                            i = i3;
                            a37Var = a37Var2;
                            w57Var.b.g0(a37Var);
                            i3 = i + 1;
                            z5 = z;
                            ptVar2 = ptVar;
                            L = yu5Var;
                            d47Var2 = d47Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            d47Var = d47Var2;
                            z = z5;
                            ptVar = ptVar2;
                            i = i3;
                            a37Var = a37Var2;
                            jqd.g("MediaSessionImpl", "Exception in " + a37Var, e);
                            i3 = i + 1;
                            z5 = z;
                            ptVar2 = ptVar;
                            L = yu5Var;
                            d47Var2 = d47Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    d47Var = d47Var2;
                    z = z5;
                    yu5Var = L;
                } catch (RemoteException e3) {
                    e = e3;
                    d47Var = d47Var2;
                    z = z5;
                    yu5Var = L;
                }
                i3 = i + 1;
                z5 = z;
                ptVar2 = ptVar;
                L = yu5Var;
                d47Var2 = d47Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        xad.d(message.what, "Invalid message what=");
    }
}
