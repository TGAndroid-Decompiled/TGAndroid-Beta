package defpackage;

import android.view.View;
import android.view.WindowManager;
public final class tcb implements Runnable {
    public final byte a;
    public final jeb b;

    public tcb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override
    public final void run() {
        ydb ydbVar;
        ieb iebVar;
        byte b = this.a;
        t09 t09Var = null;
        int i = 0;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.q();
                return;
            case 1:
                jebVar.getClass();
                jebVar.e(1.0f, true, new tcb(jebVar, (byte) 3));
                jebVar.c1.b(true, true);
                return;
            case 2:
                rab rabVar = jebVar.L1;
                if (rabVar != null) {
                    rabVar.y0 = !rabVar.y0;
                    ydb ydbVar2 = jebVar.Y0;
                    if (ydbVar2 != null) {
                        ydbVar2.u(rabVar);
                    }
                    ndb ndbVar = jebVar.w1;
                    if (ndbVar != null && ndbVar.B0 != null) {
                        while (i < jebVar.w1.B0.getChildCount()) {
                            View childAt = jebVar.w1.B0.getChildAt(i);
                            if (childAt instanceof i57) {
                                ((i57) childAt).setupTheme(jebVar.L1);
                            }
                            i++;
                        }
                    }
                    jebVar.o0(true);
                    return;
                }
                return;
            case 3:
            case 22:
                jebVar.O();
                return;
            case 4:
                jebVar.p(true);
                return;
            case 5:
                jebVar.a0(false);
                return;
            case 6:
                jebVar.B0.setCameraThumb(jebVar.z());
                odb odbVar = jebVar.C0;
                if (odbVar != null) {
                    odbVar.destroy(true, null);
                    gl.C2(jebVar.C0);
                    xdb xdbVar = jebVar.B0;
                    if (xdbVar != null) {
                        xdbVar.setCameraView(null);
                    }
                    jebVar.C0 = null;
                    return;
                }
                return;
            case 7:
                jebVar.B0.setCameraThumb(jebVar.z());
                return;
            case 8:
                if (jebVar.g0 == 1) {
                    jebVar.l0(2, false, true);
                    return;
                }
                return;
            case 9:
                fdb fdbVar = jebVar.e1;
                if (fdbVar != null) {
                    int i2 = -(gl.M(24.0f) + jebVar.d1.getEditTextHeight());
                    avb avbVar = jebVar.a1;
                    if (avbVar != null) {
                        i = avbVar.getContentHeight() - gl.M(5.0f);
                    }
                    fdbVar.setTranslationY(i2 - i);
                    return;
                }
                return;
            case 10:
                xdb xdbVar2 = jebVar.B0;
                if (xdbVar2 != null) {
                    u09 u09Var = xdbVar2.c;
                    if (jebVar.E0.E) {
                        t09Var = (t09) jebVar.D0.d;
                    }
                    u09Var.b(t09Var);
                    return;
                }
                return;
            case 11:
                jebVar.m0(true);
                return;
            case 12:
                jebVar.r();
                return;
            case 13:
                zdb zdbVar = jebVar.d1;
                if (zdbVar != null) {
                    zdbVar.m();
                    return;
                }
                return;
            case 14:
                if (jebVar.h0 == -1 && jebVar.g0 == 1) {
                    zdb zdbVar2 = jebVar.d1;
                    if (!zdbVar2.p0 && !zdbVar2.O1) {
                        avb avbVar2 = jebVar.a1;
                        if (avbVar2.Q) {
                            avbVar2.Q = false;
                            if (avbVar2.F && avbVar2.h == null) {
                                avbVar2.H = true;
                                uub uubVar = avbVar2.a;
                                if (uubVar != null) {
                                    uubVar.e1(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        fdb fdbVar2 = jebVar.e1;
                        if (fdbVar2.N) {
                            fdbVar2.d(false, true);
                            return;
                        }
                        jebVar.l0(0, false, true);
                        ndb ndbVar2 = jebVar.w1;
                        if (ndbVar2 != null) {
                            ndbVar2.Q0(2);
                            ndbVar2.Z1 = true;
                            ndbVar2.l0(true);
                            jebVar.w1.w0 = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                jebVar.O1 = true;
                jebVar.c1.setShareEnabled(false);
                pq3 pq3Var = jebVar.f1;
                pq3Var.getClass();
                pq3Var.c(sc6.N0("VideoConvertFail"));
                return;
            case 16:
                jebVar.B0.setCameraThumb(jebVar.z());
                return;
            case 17:
                ieb iebVar2 = jebVar.n;
                g63 g63Var = jebVar.a;
                new e31(iebVar2, g63Var).Q(2131624343, 36, gl.O2(sc6.M0(2131744227, null), pqb.Xc, 0, new tcb(jebVar, (byte) 26), g63Var)).k(true);
                return;
            case 18:
                jebVar.e(1.0f, true, new tcb(jebVar, (byte) 22));
                return;
            case 19:
                ocb ocbVar = jebVar.r0;
                if (ocbVar != null) {
                    ocbVar.dismiss();
                }
                jebVar.J(2, true);
                return;
            case 20:
                jebVar.l0(-1, false, true);
                return;
            case 21:
                jebVar.l0(-1, false, true);
                return;
            case 23:
                if (!jebVar.L1.b0 && jebVar.r0 != null && (ydbVar = jebVar.Y0) != null) {
                    ydbVar.g(new vcb(jebVar, (byte) 0), ydbVar, jebVar.x1, jebVar.A1);
                }
                jebVar.J(1, true);
                return;
            case 24:
                jebVar.j0(false);
                jebVar.f2 = null;
                return;
            case 25:
                jebVar.j0(false);
                jebVar.f2 = null;
                return;
            case 26:
                jebVar.T();
                return;
            case 27:
                WindowManager windowManager = jebVar.f;
                if (windowManager != null && (iebVar = jebVar.n) != null && iebVar.getParent() != null) {
                    windowManager.removeView(jebVar.n);
                    return;
                }
                return;
            case 28:
                jebVar.d(false);
                jebVar.n2 = null;
                return;
            default:
                if (jebVar.u2 >= 0) {
                    ce7.e1().edit().putFloat("frontflash_warmth", jebVar.s.o).putFloat("frontflash_intensity", jebVar.s.p).apply();
                }
                jebVar.s.e(0.0f, 240L, null);
                jebVar.F0.setSelected(false);
                return;
        }
    }
}
