package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class jxb implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final jyb c;

    public jxb(jyb jybVar, byte b) {
        this.a = b;
        this.c = jybVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jyb jybVar = this.c;
        switch (b) {
            case 0:
                jybVar.H0.setRotation(this.b);
                this.b -= 45;
                jybVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(n63.g).start();
                zxb[] zxbVarArr = jybVar.y0;
                zxb zxbVar = zxbVarArr[0];
                if (zxbVar != null) {
                    Drawable background = zxbVar.getBackground();
                    if (background instanceof em7) {
                        ((em7) background).x(false);
                    } else {
                        qvb qvbVar = jybVar.w;
                        if (jybVar.b == 2) {
                            jybVar.j1 += 45;
                            while (true) {
                                int i = jybVar.j1;
                                if (i >= 360) {
                                    jybVar.j1 = i - 360;
                                } else {
                                    jybVar.f1(jybVar.b1, 0, true);
                                }
                            }
                        } else if (qvbVar != null) {
                            qvbVar.n += 45;
                            while (true) {
                                int i2 = qvbVar.n;
                                if (i2 >= 360) {
                                    qvbVar.n = i2 - 360;
                                } else {
                                    svb.t1(false, false);
                                }
                            }
                        }
                    }
                }
                zxb zxbVar2 = zxbVarArr[1];
                if (zxbVar2 != null) {
                    Drawable background2 = zxbVar2.getBackground();
                    if (background2 instanceof em7) {
                        ((em7) background2).x(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                fvb fvbVar = jybVar.T;
                jybVar.I0.setRotation(this.b);
                this.b -= 45;
                jybVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(n63.g).start();
                qvb qvbVar2 = jybVar.w;
                if (qvbVar2.i) {
                    if (fvbVar.j() != null) {
                        fvbVar.j().x(false);
                        return;
                    }
                    return;
                }
                int i3 = qvbVar2.h;
                int i4 = qvbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = qvbVar2.c;
                    }
                    qvbVar2.e = qvbVar2.f;
                    qvbVar2.f = qvbVar2.g;
                    qvbVar2.g = i3;
                    qvbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = qvbVar2.c;
                    }
                    qvbVar2.e = qvbVar2.f;
                    qvbVar2.f = qvbVar2.g;
                    qvbVar2.g = i4;
                }
                jybVar.X.e(i3, 3);
                jybVar.X.e(qvbVar2.g, 2);
                jybVar.X.e(qvbVar2.f, 1);
                p pVar = jybVar.X;
                int i5 = qvbVar2.e;
                if (i5 == 0) {
                    i5 = qvbVar2.c;
                }
                pVar.e(i5, 0);
                jybVar.M0[1].b(0, qvbVar2.e);
                jybVar.M0[1].b(1, qvbVar2.f);
                jybVar.M0[1].b(2, qvbVar2.g);
                jybVar.M0[1].b(3, qvbVar2.h);
                svb.t1(true, true);
                jybVar.w0.m1();
                return;
        }
    }
}
