package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class gb7 extends Handler {
    public boolean a;
    public boolean b;
    public final ib7 c;

    public gb7(ib7 ib7Var, Looper looper) {
        super(looper);
        this.c = ib7Var;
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
        ib7 ib7Var;
        boolean z;
        b16 b16Var;
        ru ruVar;
        int i;
        ha7 ha7Var;
        boolean z2;
        cnc cncVar;
        boolean z3;
        int i2;
        ax8 ax8Var;
        wcc wccVar;
        cnc cncVar2;
        ib7 ib7Var2 = this.c;
        cd7 cd7Var = ib7Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            lx8 lx8Var = ib7Var2.s;
            ib7Var2.t();
            wcc T0 = ib7Var2.t.T0();
            ib7Var2.t();
            lx8 c = lx8Var.c(T0, ib7Var2.t.R0(), ib7Var2.s.k);
            ib7Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            lx8 b0 = cd7Var.b0(c);
            bb7 bb7Var = cd7Var.b;
            lx8 a0 = cd7Var.a0(b0);
            cnc cncVar3 = a0.F;
            wcc wccVar2 = a0.j;
            b16 P = bb7Var.P();
            ru ruVar2 = (ru) bb7Var.c;
            int i3 = 0;
            while (i3 < P.size()) {
                ha7 ha7Var2 = (ha7) P.get(i3);
                try {
                    if (!bb7Var.c0(ha7Var2)) {
                        ib7Var = ib7Var2;
                        z = z5;
                        b16Var = P;
                        ruVar = ruVar2;
                        i = i3;
                    } else {
                        bb7Var.I0();
                        tx2 tx2Var = (tx2) ruVar2.get(ha7Var2);
                        tx2Var.getClass();
                        wcc wccVar3 = tx2Var.h;
                        bb7Var.I0();
                        tx2 tx2Var2 = (tx2) ruVar2.get(ha7Var2);
                        tx2Var2.getClass();
                        cnc cncVar4 = tx2Var2.i;
                        if (z5 && wccVar2.equals(wccVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && cncVar3.equals(cncVar4)) {
                            cncVar = cncVar4;
                            z3 = z4;
                        } else {
                            cncVar = cncVar4;
                            z3 = false;
                        }
                        s11 V = bb7Var.V(ha7Var2);
                        if (V != null) {
                            i2 = V.d();
                        } else if (!ib7Var2.g(ha7Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        bb7Var.I0();
                        tx2 tx2Var3 = (tx2) ruVar2.get(ha7Var2);
                        bb7Var.I0();
                        tx2 tx2Var4 = (tx2) ruVar2.get(ha7Var2);
                        bb7Var.I0();
                        tx2 tx2Var5 = (tx2) ruVar2.get(ha7Var2);
                        if (tx2Var5 != null) {
                            ax8Var = tx2Var5.e;
                        } else {
                            ax8Var = null;
                        }
                        ib7Var2.t();
                        ax8 a = eif.a(ax8Var, ib7Var2.t.q());
                        b16Var = P;
                        try {
                            ga7 ga7Var = ha7Var2.e;
                            ga7Var.getClass();
                            z = z5;
                            ha7Var = ha7Var2;
                            boolean z7 = z2;
                            ib7Var = ib7Var2;
                            ruVar = ruVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                ga7Var.i(i4, a0, a, z7, z3);
                                if (z7) {
                                    wccVar = wccVar3;
                                } else {
                                    wccVar = wccVar2;
                                }
                                if (z3) {
                                    cncVar2 = cncVar;
                                } else {
                                    cncVar2 = cncVar3;
                                }
                                bb7Var.I0();
                                tx2 tx2Var6 = (tx2) ruVar.get(ha7Var);
                                if (tx2Var6 != null) {
                                    tx2Var6.h = wccVar;
                                    tx2Var6.i = cncVar2;
                                }
                            } catch (DeadObjectException unused) {
                                cd7Var.b.n0(ha7Var);
                                i3 = i + 1;
                                z5 = z;
                                ruVar2 = ruVar;
                                P = b16Var;
                                ib7Var2 = ib7Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                j3e.h("MediaSessionImpl", "Exception in " + ha7Var, e);
                                i3 = i + 1;
                                z5 = z;
                                ruVar2 = ruVar;
                                P = b16Var;
                                ib7Var2 = ib7Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            ib7Var = ib7Var2;
                            z = z5;
                            ruVar = ruVar2;
                            i = i3;
                            ha7Var = ha7Var2;
                            cd7Var.b.n0(ha7Var);
                            i3 = i + 1;
                            z5 = z;
                            ruVar2 = ruVar;
                            P = b16Var;
                            ib7Var2 = ib7Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            ib7Var = ib7Var2;
                            z = z5;
                            ruVar = ruVar2;
                            i = i3;
                            ha7Var = ha7Var2;
                            j3e.h("MediaSessionImpl", "Exception in " + ha7Var, e);
                            i3 = i + 1;
                            z5 = z;
                            ruVar2 = ruVar;
                            P = b16Var;
                            ib7Var2 = ib7Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    ib7Var = ib7Var2;
                    z = z5;
                    b16Var = P;
                } catch (RemoteException e3) {
                    e = e3;
                    ib7Var = ib7Var2;
                    z = z5;
                    b16Var = P;
                }
                i3 = i + 1;
                z5 = z;
                ruVar2 = ruVar;
                P = b16Var;
                ib7Var2 = ib7Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        uod.g(message.what, "Invalid message what=");
    }
}
