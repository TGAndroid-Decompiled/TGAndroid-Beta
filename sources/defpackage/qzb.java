package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class qzb implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final p0c c;

    public qzb(p0c p0cVar, byte b) {
        this.a = b;
        this.c = p0cVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        p0c p0cVar = this.c;
        switch (b) {
            case 0:
                p0cVar.H0.setRotation(this.b);
                this.b -= 45;
                p0cVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(f73.g).start();
                f0c[] f0cVarArr = p0cVar.y0;
                f0c f0cVar = f0cVarArr[0];
                if (f0cVar != null) {
                    Drawable background = f0cVar.getBackground();
                    if (background instanceof un7) {
                        ((un7) background).y(false);
                    } else {
                        txb txbVar = p0cVar.w;
                        if (p0cVar.b == 2) {
                            p0cVar.j1 += 45;
                            while (true) {
                                int i = p0cVar.j1;
                                if (i >= 360) {
                                    p0cVar.j1 = i - 360;
                                } else {
                                    p0cVar.g1(p0cVar.b1, 0, true);
                                }
                            }
                        } else if (txbVar != null) {
                            txbVar.n += 45;
                            while (true) {
                                int i2 = txbVar.n;
                                if (i2 >= 360) {
                                    txbVar.n = i2 - 360;
                                } else {
                                    vxb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                f0c f0cVar2 = f0cVarArr[1];
                if (f0cVar2 != null) {
                    Drawable background2 = f0cVar2.getBackground();
                    if (background2 instanceof un7) {
                        ((un7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                jxb jxbVar = p0cVar.T;
                p0cVar.I0.setRotation(this.b);
                this.b -= 45;
                p0cVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(f73.g).start();
                txb txbVar2 = p0cVar.w;
                if (txbVar2.i) {
                    if (jxbVar.k() != null) {
                        jxbVar.k().y(false);
                        return;
                    }
                    return;
                }
                int i3 = txbVar2.h;
                int i4 = txbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = txbVar2.c;
                    }
                    txbVar2.e = txbVar2.f;
                    txbVar2.f = txbVar2.g;
                    txbVar2.g = i3;
                    txbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = txbVar2.c;
                    }
                    txbVar2.e = txbVar2.f;
                    txbVar2.f = txbVar2.g;
                    txbVar2.g = i4;
                }
                p0cVar.X.e(i3, 3);
                p0cVar.X.e(txbVar2.g, 2);
                p0cVar.X.e(txbVar2.f, 1);
                p pVar = p0cVar.X;
                int i5 = txbVar2.e;
                if (i5 == 0) {
                    i5 = txbVar2.c;
                }
                pVar.e(i5, 0);
                p0cVar.M0[1].b(0, txbVar2.e);
                p0cVar.M0[1].b(1, txbVar2.f);
                p0cVar.M0[1].b(2, txbVar2.g);
                p0cVar.M0[1].b(3, txbVar2.h);
                vxb.r1(true, true);
                p0cVar.w0.m1();
                return;
        }
    }
}
