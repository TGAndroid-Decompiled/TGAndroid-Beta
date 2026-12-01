package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kub implements nq5, jb9, f1d, ed {
    public final byte a;
    public final uvb b;

    public kub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        uvb uvbVar = this.b;
        if (!(uvbVar.D1 instanceof p1d)) {
            Drawable t = imageReceiver.t();
            if (z && t != null) {
                vub vubVar = uvbVar.a;
                gl.q(t);
                vubVar.a(uvbVar.Q0(t), t, Float.valueOf(uvbVar.n1));
                if (!z2 && uvbVar.H1 && uvbVar.y1 == null) {
                    uvbVar.z0.getImageReceiver().B0 = false;
                    uvbVar.n1();
                    uvbVar.z0.getImageReceiver().B0 = true;
                }
                uvbVar.X0();
            }
        }
    }

    @Override
    public final void e(int i, int i2) {
        uvb uvbVar = this.b;
        if (!uvbVar.G1) {
            return;
        }
        uvbVar.z0.getBackground();
        float f = 1.0f;
        if (uvbVar.D0 != null) {
            f = (uvbVar.z0.getScaleX() - 1.0f) / (uvbVar.A1 - 1.0f);
        }
        uvbVar.z0.setTranslationX(i * f);
        uvbVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            boolean E2 = yc2Var.E2(f);
            uvb uvbVar = this.b;
            if (E2) {
                if (yc2Var.getMessageObject().O3()) {
                    uvbVar.d1(3, true);
                    return;
                } else {
                    uvbVar.d1(1, true);
                    return;
                }
            }
            uvbVar.d1(2, true);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        boolean z;
        byte b = this.a;
        uvb uvbVar = this.b;
        switch (b) {
            case 3:
                uvbVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                uvbVar.P0(false);
                return;
            case 5:
                ctb ctbVar = uvbVar.w;
                if (ctbVar.j == 4294967296L) {
                    ctbVar.j = 0L;
                    ctbVar.k = 0L;
                    ctbVar.l = 0L;
                    ctbVar.m = 0L;
                    uvbVar.r1(false);
                    etb.r1(false, false);
                }
                uvbVar.x = true;
                etb.t1(true);
                uvbVar.d1(2, false);
                return;
            case 6:
                ctb ctbVar2 = uvbVar.w;
                if (etb.a1() && etb.I.j0.d != 0) {
                    zsb zsbVar = ctbVar2.y;
                    ctbVar2.j = zsbVar.d;
                    ctbVar2.k = zsbVar.e;
                    ctbVar2.l = zsbVar.f;
                    ctbVar2.m = zsbVar.g;
                    ctbVar2.n = zsbVar.h;
                    String str = zsbVar.c;
                    ctbVar2.o = str;
                    float f = zsbVar.k;
                    ctbVar2.p = f;
                    uvbVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = uvbVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) uvbVar.W0.get(i2);
                                if (tL_wallPaper.pattern && ctbVar2.o.equals(tL_wallPaper.slug)) {
                                    uvbVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        uvbVar.Y0 = null;
                    }
                    uvbVar.x = true;
                    w0d w0dVar = uvbVar.L0[1];
                    if (uvbVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    w0dVar.a(z, true);
                    uvbVar.r1(false);
                    etb.r1(false, false);
                }
                Drawable background = uvbVar.z0.getBackground();
                if (background instanceof tk7) {
                    tk7 tk7Var = (tk7) background;
                    tk7Var.r(100, null);
                    boolean o = etb.I.o();
                    float f2 = uvbVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            uvbVar.z0.getImageReceiver().W(tk7Var.k);
                        }
                        nz0 nz0Var = uvbVar.V0;
                        if (nz0Var != null) {
                            nz0Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        uvbVar.n1 = -f2;
                    }
                }
                nz0 nz0Var2 = uvbVar.V0;
                if (nz0Var2 != null) {
                    nz0Var2.setProgress(uvbVar.n1);
                }
                etb.t1(true);
                uvbVar.d1(2, false);
                return;
            default:
                ctb ctbVar3 = uvbVar.w;
                if (ctbVar3.j == 4294967296L) {
                    ctbVar3.j = 0L;
                    ctbVar3.k = 0L;
                    ctbVar3.l = 0L;
                    ctbVar3.m = 0L;
                    uvbVar.r1(false);
                    etb.r1(false, false);
                }
                uvbVar.x = true;
                etb.t1(true);
                uvbVar.d1(2, false);
                return;
        }
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
