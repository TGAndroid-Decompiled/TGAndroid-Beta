package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class mvb implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final mwb c;

    public mvb(mwb mwbVar, byte b) {
        this.a = b;
        this.c = mwbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mwb mwbVar = this.c;
        switch (b) {
            case 0:
                mwbVar.H0.setRotation(this.b);
                this.b -= 45;
                mwbVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(j63.g).start();
                cwb[] cwbVarArr = mwbVar.y0;
                cwb cwbVar = cwbVarArr[0];
                if (cwbVar != null) {
                    Drawable background = cwbVar.getBackground();
                    if (background instanceof ml7) {
                        ((ml7) background).x(false);
                    } else {
                        utb utbVar = mwbVar.w;
                        if (mwbVar.b == 2) {
                            mwbVar.j1 += 45;
                            while (true) {
                                int i = mwbVar.j1;
                                if (i >= 360) {
                                    mwbVar.j1 = i - 360;
                                } else {
                                    mwbVar.f1(mwbVar.b1, 0, true);
                                }
                            }
                        } else if (utbVar != null) {
                            utbVar.n += 45;
                            while (true) {
                                int i2 = utbVar.n;
                                if (i2 >= 360) {
                                    utbVar.n = i2 - 360;
                                } else {
                                    wtb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                cwb cwbVar2 = cwbVarArr[1];
                if (cwbVar2 != null) {
                    Drawable background2 = cwbVar2.getBackground();
                    if (background2 instanceof ml7) {
                        ((ml7) background2).x(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                jtb jtbVar = mwbVar.T;
                mwbVar.I0.setRotation(this.b);
                this.b -= 45;
                mwbVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(j63.g).start();
                utb utbVar2 = mwbVar.w;
                if (utbVar2.i) {
                    if (jtbVar.j() != null) {
                        jtbVar.j().x(false);
                        return;
                    }
                    return;
                }
                int i3 = utbVar2.h;
                int i4 = utbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = utbVar2.c;
                    }
                    utbVar2.e = utbVar2.f;
                    utbVar2.f = utbVar2.g;
                    utbVar2.g = i3;
                    utbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = utbVar2.c;
                    }
                    utbVar2.e = utbVar2.f;
                    utbVar2.f = utbVar2.g;
                    utbVar2.g = i4;
                }
                mwbVar.X.e(i3, 3);
                mwbVar.X.e(utbVar2.g, 2);
                mwbVar.X.e(utbVar2.f, 1);
                p pVar = mwbVar.X;
                int i5 = utbVar2.e;
                if (i5 == 0) {
                    i5 = utbVar2.c;
                }
                pVar.e(i5, 0);
                mwbVar.M0[1].b(0, utbVar2.e);
                mwbVar.M0[1].b(1, utbVar2.f);
                mwbVar.M0[1].b(2, utbVar2.g);
                mwbVar.M0[1].b(3, utbVar2.h);
                wtb.r1(true, true);
                mwbVar.w0.m1();
                return;
        }
    }
}
