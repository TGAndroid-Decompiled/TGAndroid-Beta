package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.q;
public final class vke implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final ple c;

    public vke(ple pleVar, byte b) {
        this.a = b;
        this.c = pleVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ple pleVar = this.c;
        switch (b) {
            case 0:
                pleVar.K0.setRotation(this.b);
                this.b -= 45;
                pleVar.K0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(h63.g).start();
                gle[] gleVarArr = pleVar.B0;
                gle gleVar = gleVarArr[0];
                if (gleVar != null) {
                    Drawable background = gleVar.getBackground();
                    if (background instanceof wn7) {
                        ((wn7) background).y(false);
                    } else {
                        yie yieVar = pleVar.w;
                        if (pleVar.b == 2) {
                            pleVar.m1 += 45;
                            while (true) {
                                int i = pleVar.m1;
                                if (i >= 360) {
                                    pleVar.m1 = i - 360;
                                } else {
                                    pleVar.n1(pleVar.e1, 0, true);
                                }
                            }
                        } else if (yieVar != null) {
                            yieVar.n += 45;
                            while (true) {
                                int i2 = yieVar.n;
                                if (i2 >= 360) {
                                    yieVar.n = i2 - 360;
                                } else {
                                    aje.s1(false, false);
                                }
                            }
                        }
                    }
                }
                gle gleVar2 = gleVarArr[1];
                if (gleVar2 != null) {
                    Drawable background2 = gleVar2.getBackground();
                    if (background2 instanceof wn7) {
                        ((wn7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                oie oieVar = pleVar.W;
                pleVar.L0.setRotation(this.b);
                this.b -= 45;
                pleVar.L0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(h63.g).start();
                yie yieVar2 = pleVar.w;
                if (yieVar2.i) {
                    if (oieVar.j() != null) {
                        oieVar.j().y(false);
                        return;
                    }
                    return;
                }
                int i3 = yieVar2.h;
                int i4 = yieVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = yieVar2.c;
                    }
                    yieVar2.e = yieVar2.f;
                    yieVar2.f = yieVar2.g;
                    yieVar2.g = i3;
                    yieVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = yieVar2.c;
                    }
                    yieVar2.e = yieVar2.f;
                    yieVar2.f = yieVar2.g;
                    yieVar2.g = i4;
                }
                pleVar.a0.e(i3, 3);
                pleVar.a0.e(yieVar2.g, 2);
                pleVar.a0.e(yieVar2.f, 1);
                q qVar = pleVar.a0;
                int i5 = yieVar2.e;
                if (i5 == 0) {
                    i5 = yieVar2.c;
                }
                qVar.e(i5, 0);
                pleVar.P0[1].b(0, yieVar2.e);
                pleVar.P0[1].b(1, yieVar2.f);
                pleVar.P0[1].b(2, yieVar2.g);
                pleVar.P0[1].b(3, yieVar2.h);
                aje.s1(true, true);
                pleVar.z0.n1();
                return;
        }
    }
}
