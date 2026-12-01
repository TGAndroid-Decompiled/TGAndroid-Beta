package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class pub implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final pvb c;

    public pub(pvb pvbVar, byte b) {
        this.a = b;
        this.c = pvbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pvb pvbVar = this.c;
        switch (b) {
            case 0:
                pvbVar.H0.setRotation(this.b);
                this.b -= 45;
                pvbVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(q53.g).start();
                fvb[] fvbVarArr = pvbVar.y0;
                fvb fvbVar = fvbVarArr[0];
                if (fvbVar != null) {
                    Drawable background = fvbVar.getBackground();
                    if (background instanceof sk7) {
                        ((sk7) background).v(false);
                    } else {
                        xsb xsbVar = pvbVar.w;
                        if (pvbVar.b == 2) {
                            pvbVar.j1 += 45;
                            while (true) {
                                int i = pvbVar.j1;
                                if (i >= 360) {
                                    pvbVar.j1 = i - 360;
                                } else {
                                    pvbVar.e1(pvbVar.b1, 0, true);
                                }
                            }
                        } else if (xsbVar != null) {
                            xsbVar.n += 45;
                            while (true) {
                                int i2 = xsbVar.n;
                                if (i2 >= 360) {
                                    xsbVar.n = i2 - 360;
                                } else {
                                    zsb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                fvb fvbVar2 = fvbVarArr[1];
                if (fvbVar2 != null) {
                    Drawable background2 = fvbVar2.getBackground();
                    if (background2 instanceof sk7) {
                        ((sk7) background2).v(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                nsb nsbVar = pvbVar.T;
                pvbVar.I0.setRotation(this.b);
                this.b -= 45;
                pvbVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(q53.g).start();
                xsb xsbVar2 = pvbVar.w;
                if (xsbVar2.i) {
                    if (nsbVar.j() != null) {
                        nsbVar.j().v(false);
                        return;
                    }
                    return;
                }
                int i3 = xsbVar2.h;
                int i4 = xsbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = xsbVar2.c;
                    }
                    xsbVar2.e = xsbVar2.f;
                    xsbVar2.f = xsbVar2.g;
                    xsbVar2.g = i3;
                    xsbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = xsbVar2.c;
                    }
                    xsbVar2.e = xsbVar2.f;
                    xsbVar2.f = xsbVar2.g;
                    xsbVar2.g = i4;
                }
                pvbVar.X.e(i3, 3);
                pvbVar.X.e(xsbVar2.g, 2);
                pvbVar.X.e(xsbVar2.f, 1);
                p pVar = pvbVar.X;
                int i5 = xsbVar2.e;
                if (i5 == 0) {
                    i5 = xsbVar2.c;
                }
                pVar.e(i5, 0);
                pvbVar.M0[1].b(0, xsbVar2.e);
                pvbVar.M0[1].b(1, xsbVar2.f);
                pvbVar.M0[1].b(2, xsbVar2.g);
                pvbVar.M0[1].b(3, xsbVar2.h);
                zsb.r1(true, true);
                pvbVar.w0.l1();
                return;
        }
    }
}
