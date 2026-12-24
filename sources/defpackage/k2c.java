package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class k2c implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final k3c c;

    public k2c(k3c k3cVar, byte b) {
        this.a = b;
        this.c = k3cVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        k3c k3cVar = this.c;
        switch (b) {
            case 0:
                k3cVar.H0.setRotation(this.b);
                this.b -= 45;
                k3cVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(a73.g).start();
                a3c[] a3cVarArr = k3cVar.y0;
                a3c a3cVar = a3cVarArr[0];
                if (a3cVar != null) {
                    Drawable background = a3cVar.getBackground();
                    if (background instanceof cp7) {
                        ((cp7) background).y(false);
                    } else {
                        n0c n0cVar = k3cVar.w;
                        if (k3cVar.b == 2) {
                            k3cVar.j1 += 45;
                            while (true) {
                                int i = k3cVar.j1;
                                if (i >= 360) {
                                    k3cVar.j1 = i - 360;
                                } else {
                                    k3cVar.g1(k3cVar.b1, 0, true);
                                }
                            }
                        } else if (n0cVar != null) {
                            n0cVar.n += 45;
                            while (true) {
                                int i2 = n0cVar.n;
                                if (i2 >= 360) {
                                    n0cVar.n = i2 - 360;
                                } else {
                                    p0c.r1(false, false);
                                }
                            }
                        }
                    }
                }
                a3c a3cVar2 = a3cVarArr[1];
                if (a3cVar2 != null) {
                    Drawable background2 = a3cVar2.getBackground();
                    if (background2 instanceof cp7) {
                        ((cp7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                c0c c0cVar = k3cVar.T;
                k3cVar.I0.setRotation(this.b);
                this.b -= 45;
                k3cVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(a73.g).start();
                n0c n0cVar2 = k3cVar.w;
                if (n0cVar2.i) {
                    if (c0cVar.j() != null) {
                        c0cVar.j().y(false);
                        return;
                    }
                    return;
                }
                int i3 = n0cVar2.h;
                int i4 = n0cVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = n0cVar2.c;
                    }
                    n0cVar2.e = n0cVar2.f;
                    n0cVar2.f = n0cVar2.g;
                    n0cVar2.g = i3;
                    n0cVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = n0cVar2.c;
                    }
                    n0cVar2.e = n0cVar2.f;
                    n0cVar2.f = n0cVar2.g;
                    n0cVar2.g = i4;
                }
                k3cVar.X.e(i3, 3);
                k3cVar.X.e(n0cVar2.g, 2);
                k3cVar.X.e(n0cVar2.f, 1);
                p pVar = k3cVar.X;
                int i5 = n0cVar2.e;
                if (i5 == 0) {
                    i5 = n0cVar2.c;
                }
                pVar.e(i5, 0);
                k3cVar.M0[1].b(0, n0cVar2.e);
                k3cVar.M0[1].b(1, n0cVar2.f);
                k3cVar.M0[1].b(2, n0cVar2.g);
                k3cVar.M0[1].b(3, n0cVar2.h);
                p0c.r1(true, true);
                k3cVar.w0.n1();
                return;
        }
    }
}
