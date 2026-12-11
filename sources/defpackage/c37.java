package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class c37 extends Handler {
    public boolean a;
    public boolean b;
    public final e37 c;

    public c37(e37 e37Var, Looper looper) {
        super(looper);
        this.c = e37Var;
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
        e37 e37Var;
        boolean z;
        bu5 bu5Var;
        ot otVar;
        int i;
        d27 d27Var;
        boolean z2;
        lac lacVar;
        boolean z3;
        int i2;
        qn8 qn8Var;
        j0c j0cVar;
        lac lacVar2;
        e37 e37Var2 = this.c;
        y47 y47Var = e37Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            bo8 bo8Var = e37Var2.s;
            e37Var2.t();
            j0c T0 = e37Var2.t.T0();
            e37Var2.t();
            bo8 c = bo8Var.c(T0, e37Var2.t.R0(), e37Var2.s.k);
            e37Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            bo8 b0 = y47Var.b0(c);
            x27 x27Var = y47Var.b;
            bo8 a0 = y47Var.a0(b0);
            lac lacVar3 = a0.F;
            j0c j0cVar2 = a0.j;
            bu5 M = x27Var.M();
            ot otVar2 = (ot) x27Var.c;
            int i3 = 0;
            while (i3 < M.size()) {
                d27 d27Var2 = (d27) M.get(i3);
                try {
                    if (!x27Var.X(d27Var2)) {
                        e37Var = e37Var2;
                        z = z5;
                        bu5Var = M;
                        otVar = otVar2;
                        i = i3;
                    } else {
                        x27Var.F0();
                        yu2 yu2Var = (yu2) otVar2.get(d27Var2);
                        yu2Var.getClass();
                        j0c j0cVar3 = yu2Var.h;
                        x27Var.F0();
                        yu2 yu2Var2 = (yu2) otVar2.get(d27Var2);
                        yu2Var2.getClass();
                        lac lacVar4 = yu2Var2.i;
                        if (z5 && j0cVar2.equals(j0cVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && lacVar3.equals(lacVar4)) {
                            lacVar = lacVar4;
                            z3 = z4;
                        } else {
                            lacVar = lacVar4;
                            z3 = false;
                        }
                        e01 R = x27Var.R(d27Var2);
                        if (R != null) {
                            i2 = R.d();
                        } else if (!e37Var2.g(d27Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        x27Var.F0();
                        yu2 yu2Var3 = (yu2) otVar2.get(d27Var2);
                        x27Var.F0();
                        yu2 yu2Var4 = (yu2) otVar2.get(d27Var2);
                        x27Var.F0();
                        yu2 yu2Var5 = (yu2) otVar2.get(d27Var2);
                        if (yu2Var5 != null) {
                            qn8Var = yu2Var5.e;
                        } else {
                            qn8Var = null;
                        }
                        e37Var2.t();
                        qn8 a = q2f.a(qn8Var, e37Var2.t.q());
                        bu5Var = M;
                        try {
                            c27 c27Var = d27Var2.e;
                            c27Var.getClass();
                            z = z5;
                            d27Var = d27Var2;
                            boolean z7 = z2;
                            e37Var = e37Var2;
                            otVar = otVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                c27Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    j0cVar = j0cVar3;
                                } else {
                                    j0cVar = j0cVar2;
                                }
                                if (z3) {
                                    lacVar2 = lacVar;
                                } else {
                                    lacVar2 = lacVar3;
                                }
                                x27Var.F0();
                                yu2 yu2Var6 = (yu2) otVar.get(d27Var);
                                if (yu2Var6 != null) {
                                    yu2Var6.h = j0cVar;
                                    yu2Var6.i = lacVar2;
                                }
                            } catch (DeadObjectException unused) {
                                y47Var.b.i0(d27Var);
                                i3 = i + 1;
                                z5 = z;
                                otVar2 = otVar;
                                M = bu5Var;
                                e37Var2 = e37Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                hod.g("MediaSessionImpl", "Exception in " + d27Var, e);
                                i3 = i + 1;
                                z5 = z;
                                otVar2 = otVar;
                                M = bu5Var;
                                e37Var2 = e37Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            e37Var = e37Var2;
                            z = z5;
                            otVar = otVar2;
                            i = i3;
                            d27Var = d27Var2;
                            y47Var.b.i0(d27Var);
                            i3 = i + 1;
                            z5 = z;
                            otVar2 = otVar;
                            M = bu5Var;
                            e37Var2 = e37Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            e37Var = e37Var2;
                            z = z5;
                            otVar = otVar2;
                            i = i3;
                            d27Var = d27Var2;
                            hod.g("MediaSessionImpl", "Exception in " + d27Var, e);
                            i3 = i + 1;
                            z5 = z;
                            otVar2 = otVar;
                            M = bu5Var;
                            e37Var2 = e37Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    e37Var = e37Var2;
                    z = z5;
                    bu5Var = M;
                } catch (RemoteException e3) {
                    e = e3;
                    e37Var = e37Var2;
                    z = z5;
                    bu5Var = M;
                }
                i3 = i + 1;
                z5 = z;
                otVar2 = otVar;
                M = bu5Var;
                e37Var2 = e37Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        t8d.g(message.what, "Invalid message what=");
    }
}
