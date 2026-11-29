package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class tz6 extends Handler {
    public boolean a;
    public boolean b;
    public final vz6 c;

    public tz6(vz6 vz6Var, Looper looper) {
        super(looper);
        this.c = vz6Var;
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
        vz6 vz6Var;
        boolean z;
        kq5 kq5Var;
        qt qtVar;
        int i;
        uy6 uy6Var;
        boolean z2;
        g5c g5cVar;
        boolean z3;
        int i2;
        ki8 ki8Var;
        cvb cvbVar;
        g5c g5cVar2;
        vz6 vz6Var2 = this.c;
        p17 p17Var = vz6Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            vi8 vi8Var = vz6Var2.s;
            vz6Var2.t();
            cvb T0 = vz6Var2.t.T0();
            vz6Var2.t();
            vi8 c = vi8Var.c(T0, vz6Var2.t.R0(), vz6Var2.s.k);
            vz6Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            vi8 b0 = p17Var.b0(c);
            oz6 oz6Var = p17Var.b;
            vi8 a0 = p17Var.a0(b0);
            g5c g5cVar3 = a0.F;
            cvb cvbVar2 = a0.j;
            kq5 L = oz6Var.L();
            qt qtVar2 = (qt) oz6Var.c;
            int i3 = 0;
            while (i3 < L.size()) {
                uy6 uy6Var2 = (uy6) L.get(i3);
                try {
                    if (!oz6Var.W(uy6Var2)) {
                        vz6Var = vz6Var2;
                        z = z5;
                        kq5Var = L;
                        qtVar = qtVar2;
                        i = i3;
                    } else {
                        oz6Var.B0();
                        au2 au2Var = (au2) qtVar2.get(uy6Var2);
                        au2Var.getClass();
                        cvb cvbVar3 = au2Var.h;
                        oz6Var.B0();
                        au2 au2Var2 = (au2) qtVar2.get(uy6Var2);
                        au2Var2.getClass();
                        g5c g5cVar4 = au2Var2.i;
                        if (z5 && cvbVar2.equals(cvbVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && g5cVar3.equals(g5cVar4)) {
                            g5cVar = g5cVar4;
                            z3 = z4;
                        } else {
                            g5cVar = g5cVar4;
                            z3 = false;
                        }
                        vz0 Q = oz6Var.Q(uy6Var2);
                        if (Q != null) {
                            i2 = Q.d();
                        } else if (!vz6Var2.g(uy6Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        oz6Var.B0();
                        au2 au2Var3 = (au2) qtVar2.get(uy6Var2);
                        oz6Var.B0();
                        au2 au2Var4 = (au2) qtVar2.get(uy6Var2);
                        oz6Var.B0();
                        au2 au2Var5 = (au2) qtVar2.get(uy6Var2);
                        if (au2Var5 != null) {
                            ki8Var = au2Var5.e;
                        } else {
                            ki8Var = null;
                        }
                        vz6Var2.t();
                        ki8 a = axe.a(ki8Var, vz6Var2.t.q());
                        kq5Var = L;
                        try {
                            ty6 ty6Var = uy6Var2.e;
                            ty6Var.getClass();
                            z = z5;
                            uy6Var = uy6Var2;
                            boolean z7 = z2;
                            vz6Var = vz6Var2;
                            qtVar = qtVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                ty6Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    cvbVar = cvbVar3;
                                } else {
                                    cvbVar = cvbVar2;
                                }
                                if (z3) {
                                    g5cVar2 = g5cVar;
                                } else {
                                    g5cVar2 = g5cVar3;
                                }
                                oz6Var.B0();
                                au2 au2Var6 = (au2) qtVar.get(uy6Var);
                                if (au2Var6 != null) {
                                    au2Var6.h = cvbVar;
                                    au2Var6.i = g5cVar2;
                                }
                            } catch (DeadObjectException unused) {
                                p17Var.b.g0(uy6Var);
                                i3 = i + 1;
                                z5 = z;
                                qtVar2 = qtVar;
                                L = kq5Var;
                                vz6Var2 = vz6Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                rid.g("MediaSessionImpl", "Exception in " + uy6Var, e);
                                i3 = i + 1;
                                z5 = z;
                                qtVar2 = qtVar;
                                L = kq5Var;
                                vz6Var2 = vz6Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            vz6Var = vz6Var2;
                            z = z5;
                            qtVar = qtVar2;
                            i = i3;
                            uy6Var = uy6Var2;
                            p17Var.b.g0(uy6Var);
                            i3 = i + 1;
                            z5 = z;
                            qtVar2 = qtVar;
                            L = kq5Var;
                            vz6Var2 = vz6Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            vz6Var = vz6Var2;
                            z = z5;
                            qtVar = qtVar2;
                            i = i3;
                            uy6Var = uy6Var2;
                            rid.g("MediaSessionImpl", "Exception in " + uy6Var, e);
                            i3 = i + 1;
                            z5 = z;
                            qtVar2 = qtVar;
                            L = kq5Var;
                            vz6Var2 = vz6Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    vz6Var = vz6Var2;
                    z = z5;
                    kq5Var = L;
                } catch (RemoteException e3) {
                    e = e3;
                    vz6Var = vz6Var2;
                    z = z5;
                    kq5Var = L;
                }
                i3 = i + 1;
                z5 = z;
                qtVar2 = qtVar;
                L = kq5Var;
                vz6Var2 = vz6Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        w3d.g(message.what, "Invalid message what=");
    }
}
