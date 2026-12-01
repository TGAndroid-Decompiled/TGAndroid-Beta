package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class sub implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final svb c;

    public sub(svb svbVar, byte b) {
        this.a = b;
        this.c = svbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        svb svbVar = this.c;
        switch (b) {
            case 0:
                svbVar.H0.setRotation(this.b);
                this.b -= 45;
                svbVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(q53.g).start();
                ivb[] ivbVarArr = svbVar.y0;
                ivb ivbVar = ivbVarArr[0];
                if (ivbVar != null) {
                    Drawable background = ivbVar.getBackground();
                    if (background instanceof tk7) {
                        ((tk7) background).v(false);
                    } else {
                        atb atbVar = svbVar.w;
                        if (svbVar.b == 2) {
                            svbVar.j1 += 45;
                            while (true) {
                                int i = svbVar.j1;
                                if (i >= 360) {
                                    svbVar.j1 = i - 360;
                                } else {
                                    svbVar.e1(svbVar.b1, 0, true);
                                }
                            }
                        } else if (atbVar != null) {
                            atbVar.n += 45;
                            while (true) {
                                int i2 = atbVar.n;
                                if (i2 >= 360) {
                                    atbVar.n = i2 - 360;
                                } else {
                                    ctb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                ivb ivbVar2 = ivbVarArr[1];
                if (ivbVar2 != null) {
                    Drawable background2 = ivbVar2.getBackground();
                    if (background2 instanceof tk7) {
                        ((tk7) background2).v(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                qsb qsbVar = svbVar.T;
                svbVar.I0.setRotation(this.b);
                this.b -= 45;
                svbVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(q53.g).start();
                atb atbVar2 = svbVar.w;
                if (atbVar2.i) {
                    if (qsbVar.j() != null) {
                        qsbVar.j().v(false);
                        return;
                    }
                    return;
                }
                int i3 = atbVar2.h;
                int i4 = atbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = atbVar2.c;
                    }
                    atbVar2.e = atbVar2.f;
                    atbVar2.f = atbVar2.g;
                    atbVar2.g = i3;
                    atbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = atbVar2.c;
                    }
                    atbVar2.e = atbVar2.f;
                    atbVar2.f = atbVar2.g;
                    atbVar2.g = i4;
                }
                svbVar.X.e(i3, 3);
                svbVar.X.e(atbVar2.g, 2);
                svbVar.X.e(atbVar2.f, 1);
                p pVar = svbVar.X;
                int i5 = atbVar2.e;
                if (i5 == 0) {
                    i5 = atbVar2.c;
                }
                pVar.e(i5, 0);
                svbVar.M0[1].b(0, atbVar2.e);
                svbVar.M0[1].b(1, atbVar2.f);
                svbVar.M0[1].b(2, atbVar2.g);
                svbVar.M0[1].b(3, atbVar2.h);
                ctb.r1(true, true);
                svbVar.w0.l1();
                return;
        }
    }
}
