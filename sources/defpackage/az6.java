package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class az6 extends Handler {
    public boolean a;
    public boolean b;
    public final cz6 c;

    public az6(cz6 cz6Var, Looper looper) {
        super(looper);
        this.c = cz6Var;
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
        cz6 cz6Var;
        boolean z;
        op5 op5Var;
        ps psVar;
        int i;
        by6 by6Var;
        boolean z2;
        w4c w4cVar;
        boolean z3;
        int i2;
        bi8 bi8Var;
        qub qubVar;
        w4c w4cVar2;
        cz6 cz6Var2 = this.c;
        w07 w07Var = cz6Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            mi8 mi8Var = cz6Var2.s;
            cz6Var2.t();
            qub T0 = cz6Var2.t.T0();
            cz6Var2.t();
            mi8 c = mi8Var.c(T0, cz6Var2.t.R0(), cz6Var2.s.k);
            cz6Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            mi8 b0 = w07Var.b0(c);
            vy6 vy6Var = w07Var.b;
            mi8 a0 = w07Var.a0(b0);
            w4c w4cVar3 = a0.F;
            qub qubVar2 = a0.j;
            op5 L = vy6Var.L();
            ps psVar2 = (ps) vy6Var.c;
            int i3 = 0;
            while (i3 < L.size()) {
                by6 by6Var2 = (by6) L.get(i3);
                try {
                    if (!vy6Var.Y(by6Var2)) {
                        cz6Var = cz6Var2;
                        z = z5;
                        op5Var = L;
                        psVar = psVar2;
                        i = i3;
                    } else {
                        vy6Var.D0();
                        dt2 dt2Var = (dt2) psVar2.get(by6Var2);
                        dt2Var.getClass();
                        qub qubVar3 = dt2Var.h;
                        vy6Var.D0();
                        dt2 dt2Var2 = (dt2) psVar2.get(by6Var2);
                        dt2Var2.getClass();
                        w4c w4cVar4 = dt2Var2.i;
                        if (z5 && qubVar2.equals(qubVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && w4cVar3.equals(w4cVar4)) {
                            w4cVar = w4cVar4;
                            z3 = z4;
                        } else {
                            w4cVar = w4cVar4;
                            z3 = false;
                        }
                        wy0 Q = vy6Var.Q(by6Var2);
                        if (Q != null) {
                            i2 = Q.d();
                        } else if (!cz6Var2.g(by6Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        vy6Var.D0();
                        dt2 dt2Var3 = (dt2) psVar2.get(by6Var2);
                        vy6Var.D0();
                        dt2 dt2Var4 = (dt2) psVar2.get(by6Var2);
                        vy6Var.D0();
                        dt2 dt2Var5 = (dt2) psVar2.get(by6Var2);
                        if (dt2Var5 != null) {
                            bi8Var = dt2Var5.e;
                        } else {
                            bi8Var = null;
                        }
                        cz6Var2.t();
                        bi8 a = lwe.a(bi8Var, cz6Var2.t.q());
                        op5Var = L;
                        try {
                            ay6 ay6Var = by6Var2.e;
                            ay6Var.getClass();
                            z = z5;
                            by6Var = by6Var2;
                            boolean z7 = z2;
                            cz6Var = cz6Var2;
                            psVar = psVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                ay6Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    qubVar = qubVar3;
                                } else {
                                    qubVar = qubVar2;
                                }
                                if (z3) {
                                    w4cVar2 = w4cVar;
                                } else {
                                    w4cVar2 = w4cVar3;
                                }
                                vy6Var.D0();
                                dt2 dt2Var6 = (dt2) psVar.get(by6Var);
                                if (dt2Var6 != null) {
                                    dt2Var6.h = qubVar;
                                    dt2Var6.i = w4cVar2;
                                }
                            } catch (DeadObjectException unused) {
                                w07Var.b.k0(by6Var);
                                i3 = i + 1;
                                z5 = z;
                                psVar2 = psVar;
                                L = op5Var;
                                cz6Var2 = cz6Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                bid.g("MediaSessionImpl", "Exception in " + by6Var, e);
                                i3 = i + 1;
                                z5 = z;
                                psVar2 = psVar;
                                L = op5Var;
                                cz6Var2 = cz6Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            cz6Var = cz6Var2;
                            z = z5;
                            psVar = psVar2;
                            i = i3;
                            by6Var = by6Var2;
                            w07Var.b.k0(by6Var);
                            i3 = i + 1;
                            z5 = z;
                            psVar2 = psVar;
                            L = op5Var;
                            cz6Var2 = cz6Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            cz6Var = cz6Var2;
                            z = z5;
                            psVar = psVar2;
                            i = i3;
                            by6Var = by6Var2;
                            bid.g("MediaSessionImpl", "Exception in " + by6Var, e);
                            i3 = i + 1;
                            z5 = z;
                            psVar2 = psVar;
                            L = op5Var;
                            cz6Var2 = cz6Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    cz6Var = cz6Var2;
                    z = z5;
                    op5Var = L;
                } catch (RemoteException e3) {
                    e = e3;
                    cz6Var = cz6Var2;
                    z = z5;
                    op5Var = L;
                }
                i3 = i + 1;
                z5 = z;
                psVar2 = psVar;
                L = op5Var;
                cz6Var2 = cz6Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        m6d.e(message.what, "Invalid message what=");
    }
}
