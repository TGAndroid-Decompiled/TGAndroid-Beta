package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class cvb implements hr5, ac9, c2d, md {
    public final byte a;
    public final mwb b;

    public cvb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        mwb mwbVar = this.b;
        if (!(mwbVar.D1 instanceof n2d)) {
            Drawable t = imageReceiver.t();
            if (z && t != null) {
                nvb nvbVar = mwbVar.a;
                ol.q(t);
                nvbVar.a(mwbVar.Q0(t), t, Float.valueOf(mwbVar.n1));
                if (!z2 && mwbVar.H1 && mwbVar.y1 == null) {
                    mwbVar.z0.getImageReceiver().B0 = false;
                    mwbVar.n1();
                    mwbVar.z0.getImageReceiver().B0 = true;
                }
                mwbVar.X0();
            }
        }
    }

    @Override
    public final void e(int i, int i2) {
        mwb mwbVar = this.b;
        if (!mwbVar.G1) {
            return;
        }
        mwbVar.z0.getBackground();
        float f = 1.0f;
        if (mwbVar.D0 != null) {
            f = (mwbVar.z0.getScaleX() - 1.0f) / (mwbVar.A1 - 1.0f);
        }
        mwbVar.z0.setTranslationX(i * f);
        mwbVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            boolean E2 = ld2Var.E2(f);
            mwb mwbVar = this.b;
            if (E2) {
                if (ld2Var.getMessageObject().O3()) {
                    mwbVar.d1(3, true);
                    return;
                } else {
                    mwbVar.d1(1, true);
                    return;
                }
            }
            mwbVar.d1(2, true);
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        boolean z;
        byte b = this.a;
        mwb mwbVar = this.b;
        switch (b) {
            case 3:
                mwbVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                mwbVar.P0(false);
                return;
            case 5:
                utb utbVar = mwbVar.w;
                if (utbVar.j == 4294967296L) {
                    utbVar.j = 0L;
                    utbVar.k = 0L;
                    utbVar.l = 0L;
                    utbVar.m = 0L;
                    mwbVar.r1(false);
                    wtb.r1(false, false);
                }
                mwbVar.x = true;
                wtb.t1(true);
                mwbVar.d1(2, false);
                return;
            case 6:
                utb utbVar2 = mwbVar.w;
                if (wtb.a1() && wtb.I.j0.d != 0) {
                    qtb qtbVar = utbVar2.y;
                    utbVar2.j = qtbVar.d;
                    utbVar2.k = qtbVar.e;
                    utbVar2.l = qtbVar.f;
                    utbVar2.m = qtbVar.g;
                    utbVar2.n = qtbVar.h;
                    String str = qtbVar.c;
                    utbVar2.o = str;
                    float f = qtbVar.k;
                    utbVar2.p = f;
                    mwbVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = mwbVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) mwbVar.W0.get(i2);
                                if (tL_wallPaper.pattern && utbVar2.o.equals(tL_wallPaper.slug)) {
                                    mwbVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        mwbVar.Y0 = null;
                    }
                    mwbVar.x = true;
                    q1d q1dVar = mwbVar.L0[1];
                    if (mwbVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q1dVar.a(z, true);
                    mwbVar.r1(false);
                    wtb.r1(false, false);
                }
                Drawable background = mwbVar.z0.getBackground();
                if (background instanceof ml7) {
                    ml7 ml7Var = (ml7) background;
                    ml7Var.u(100, null);
                    boolean o = wtb.I.o();
                    float f2 = mwbVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            mwbVar.z0.getImageReceiver().W(ml7Var.h);
                        }
                        zz0 zz0Var = mwbVar.V0;
                        if (zz0Var != null) {
                            zz0Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        mwbVar.n1 = -f2;
                    }
                }
                zz0 zz0Var2 = mwbVar.V0;
                if (zz0Var2 != null) {
                    zz0Var2.setProgress(mwbVar.n1);
                }
                wtb.t1(true);
                mwbVar.d1(2, false);
                return;
            default:
                utb utbVar3 = mwbVar.w;
                if (utbVar3.j == 4294967296L) {
                    utbVar3.j = 0L;
                    utbVar3.k = 0L;
                    utbVar3.l = 0L;
                    utbVar3.m = 0L;
                    mwbVar.r1(false);
                    wtb.r1(false, false);
                }
                mwbVar.x = true;
                wtb.t1(true);
                mwbVar.d1(2, false);
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
