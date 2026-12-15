package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class b0c implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final a1c c;

    public b0c(a1c a1cVar, byte b) {
        this.a = b;
        this.c = a1cVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        a1c a1cVar = this.c;
        switch (b) {
            case 0:
                a1cVar.H0.setRotation(this.b);
                this.b -= 45;
                a1cVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(f73.g).start();
                q0c[] q0cVarArr = a1cVar.y0;
                q0c q0cVar = q0cVarArr[0];
                if (q0cVar != null) {
                    Drawable background = q0cVar.getBackground();
                    if (background instanceof ao7) {
                        ((ao7) background).y(false);
                    } else {
                        eyb eybVar = a1cVar.w;
                        if (a1cVar.b == 2) {
                            a1cVar.j1 += 45;
                            while (true) {
                                int i = a1cVar.j1;
                                if (i >= 360) {
                                    a1cVar.j1 = i - 360;
                                } else {
                                    a1cVar.g1(a1cVar.b1, 0, true);
                                }
                            }
                        } else if (eybVar != null) {
                            eybVar.n += 45;
                            while (true) {
                                int i2 = eybVar.n;
                                if (i2 >= 360) {
                                    eybVar.n = i2 - 360;
                                } else {
                                    gyb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                q0c q0cVar2 = q0cVarArr[1];
                if (q0cVar2 != null) {
                    Drawable background2 = q0cVar2.getBackground();
                    if (background2 instanceof ao7) {
                        ((ao7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                uxb uxbVar = a1cVar.T;
                a1cVar.I0.setRotation(this.b);
                this.b -= 45;
                a1cVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(f73.g).start();
                eyb eybVar2 = a1cVar.w;
                if (eybVar2.i) {
                    if (uxbVar.k() != null) {
                        uxbVar.k().y(false);
                        return;
                    }
                    return;
                }
                int i3 = eybVar2.h;
                int i4 = eybVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = eybVar2.c;
                    }
                    eybVar2.e = eybVar2.f;
                    eybVar2.f = eybVar2.g;
                    eybVar2.g = i3;
                    eybVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = eybVar2.c;
                    }
                    eybVar2.e = eybVar2.f;
                    eybVar2.f = eybVar2.g;
                    eybVar2.g = i4;
                }
                a1cVar.X.e(i3, 3);
                a1cVar.X.e(eybVar2.g, 2);
                a1cVar.X.e(eybVar2.f, 1);
                p pVar = a1cVar.X;
                int i5 = eybVar2.e;
                if (i5 == 0) {
                    i5 = eybVar2.c;
                }
                pVar.e(i5, 0);
                a1cVar.M0[1].b(0, eybVar2.e);
                a1cVar.M0[1].b(1, eybVar2.f);
                a1cVar.M0[1].b(2, eybVar2.g);
                a1cVar.M0[1].b(3, eybVar2.h);
                gyb.r1(true, true);
                a1cVar.w0.m1();
                return;
        }
    }
}
