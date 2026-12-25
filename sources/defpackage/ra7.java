package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class ra7 extends Handler {
    public boolean a;
    public boolean b;
    public final ta7 c;

    public ra7(ta7 ta7Var, Looper looper) {
        super(looper);
        this.c = ta7Var;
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
        ta7 ta7Var;
        boolean z;
        x06 x06Var;
        ru ruVar;
        int i;
        s97 s97Var;
        boolean z2;
        tlc tlcVar;
        boolean z3;
        int i2;
        aw8 aw8Var;
        lbc lbcVar;
        tlc tlcVar2;
        ta7 ta7Var2 = this.c;
        nc7 nc7Var = ta7Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            lw8 lw8Var = ta7Var2.s;
            ta7Var2.t();
            lbc T0 = ta7Var2.t.T0();
            ta7Var2.t();
            lw8 c = lw8Var.c(T0, ta7Var2.t.R0(), ta7Var2.s.k);
            ta7Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            lw8 b0 = nc7Var.b0(c);
            ma7 ma7Var = nc7Var.b;
            lw8 a0 = nc7Var.a0(b0);
            tlc tlcVar3 = a0.F;
            lbc lbcVar2 = a0.j;
            x06 P = ma7Var.P();
            ru ruVar2 = (ru) ma7Var.c;
            int i3 = 0;
            while (i3 < P.size()) {
                s97 s97Var2 = (s97) P.get(i3);
                try {
                    if (!ma7Var.c0(s97Var2)) {
                        ta7Var = ta7Var2;
                        z = z5;
                        x06Var = P;
                        ruVar = ruVar2;
                        i = i3;
                    } else {
                        ma7Var.J0();
                        rx2 rx2Var = (rx2) ruVar2.get(s97Var2);
                        rx2Var.getClass();
                        lbc lbcVar3 = rx2Var.h;
                        ma7Var.J0();
                        rx2 rx2Var2 = (rx2) ruVar2.get(s97Var2);
                        rx2Var2.getClass();
                        tlc tlcVar4 = rx2Var2.i;
                        if (z5 && lbcVar2.equals(lbcVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && tlcVar3.equals(tlcVar4)) {
                            tlcVar = tlcVar4;
                            z3 = z4;
                        } else {
                            tlcVar = tlcVar4;
                            z3 = false;
                        }
                        r11 V = ma7Var.V(s97Var2);
                        if (V != null) {
                            i2 = V.d();
                        } else if (!ta7Var2.g(s97Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        ma7Var.J0();
                        rx2 rx2Var3 = (rx2) ruVar2.get(s97Var2);
                        ma7Var.J0();
                        rx2 rx2Var4 = (rx2) ruVar2.get(s97Var2);
                        ma7Var.J0();
                        rx2 rx2Var5 = (rx2) ruVar2.get(s97Var2);
                        if (rx2Var5 != null) {
                            aw8Var = rx2Var5.e;
                        } else {
                            aw8Var = null;
                        }
                        ta7Var2.t();
                        aw8 a = wgf.a(aw8Var, ta7Var2.t.q());
                        x06Var = P;
                        try {
                            r97 r97Var = s97Var2.e;
                            r97Var.getClass();
                            z = z5;
                            s97Var = s97Var2;
                            boolean z7 = z2;
                            ta7Var = ta7Var2;
                            ruVar = ruVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                r97Var.i(i4, a0, a, z7, z3);
                                if (z7) {
                                    lbcVar = lbcVar3;
                                } else {
                                    lbcVar = lbcVar2;
                                }
                                if (z3) {
                                    tlcVar2 = tlcVar;
                                } else {
                                    tlcVar2 = tlcVar3;
                                }
                                ma7Var.J0();
                                rx2 rx2Var6 = (rx2) ruVar.get(s97Var);
                                if (rx2Var6 != null) {
                                    rx2Var6.h = lbcVar;
                                    rx2Var6.i = tlcVar2;
                                }
                            } catch (DeadObjectException unused) {
                                nc7Var.b.n0(s97Var);
                                i3 = i + 1;
                                z5 = z;
                                ruVar2 = ruVar;
                                P = x06Var;
                                ta7Var2 = ta7Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                b2e.h("MediaSessionImpl", "Exception in " + s97Var, e);
                                i3 = i + 1;
                                z5 = z;
                                ruVar2 = ruVar;
                                P = x06Var;
                                ta7Var2 = ta7Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            ta7Var = ta7Var2;
                            z = z5;
                            ruVar = ruVar2;
                            i = i3;
                            s97Var = s97Var2;
                            nc7Var.b.n0(s97Var);
                            i3 = i + 1;
                            z5 = z;
                            ruVar2 = ruVar;
                            P = x06Var;
                            ta7Var2 = ta7Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            ta7Var = ta7Var2;
                            z = z5;
                            ruVar = ruVar2;
                            i = i3;
                            s97Var = s97Var2;
                            b2e.h("MediaSessionImpl", "Exception in " + s97Var, e);
                            i3 = i + 1;
                            z5 = z;
                            ruVar2 = ruVar;
                            P = x06Var;
                            ta7Var2 = ta7Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    ta7Var = ta7Var2;
                    z = z5;
                    x06Var = P;
                } catch (RemoteException e3) {
                    e = e3;
                    ta7Var = ta7Var2;
                    z = z5;
                    x06Var = P;
                }
                i3 = i + 1;
                z5 = z;
                ruVar2 = ruVar;
                P = x06Var;
                ta7Var2 = ta7Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        pod.g(message.what, "Invalid message what=");
    }
}
