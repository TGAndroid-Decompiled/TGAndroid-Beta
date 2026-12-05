package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class cxb implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final cyb c;

    public cxb(cyb cybVar, byte b) {
        this.a = b;
        this.c = cybVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cyb cybVar = this.c;
        switch (b) {
            case 0:
                cybVar.H0.setRotation(this.b);
                this.b -= 45;
                cybVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(j63.g).start();
                sxb[] sxbVarArr = cybVar.y0;
                sxb sxbVar = sxbVarArr[0];
                if (sxbVar != null) {
                    Drawable background = sxbVar.getBackground();
                    if (background instanceof yl7) {
                        ((yl7) background).x(false);
                    } else {
                        jvb jvbVar = cybVar.w;
                        if (cybVar.b == 2) {
                            cybVar.j1 += 45;
                            while (true) {
                                int i = cybVar.j1;
                                if (i >= 360) {
                                    cybVar.j1 = i - 360;
                                } else {
                                    cybVar.f1(cybVar.b1, 0, true);
                                }
                            }
                        } else if (jvbVar != null) {
                            jvbVar.n += 45;
                            while (true) {
                                int i2 = jvbVar.n;
                                if (i2 >= 360) {
                                    jvbVar.n = i2 - 360;
                                } else {
                                    lvb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                sxb sxbVar2 = sxbVarArr[1];
                if (sxbVar2 != null) {
                    Drawable background2 = sxbVar2.getBackground();
                    if (background2 instanceof yl7) {
                        ((yl7) background2).x(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                zub zubVar = cybVar.T;
                cybVar.I0.setRotation(this.b);
                this.b -= 45;
                cybVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(j63.g).start();
                jvb jvbVar2 = cybVar.w;
                if (jvbVar2.i) {
                    if (zubVar.j() != null) {
                        zubVar.j().x(false);
                        return;
                    }
                    return;
                }
                int i3 = jvbVar2.h;
                int i4 = jvbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = jvbVar2.c;
                    }
                    jvbVar2.e = jvbVar2.f;
                    jvbVar2.f = jvbVar2.g;
                    jvbVar2.g = i3;
                    jvbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = jvbVar2.c;
                    }
                    jvbVar2.e = jvbVar2.f;
                    jvbVar2.f = jvbVar2.g;
                    jvbVar2.g = i4;
                }
                cybVar.X.e(i3, 3);
                cybVar.X.e(jvbVar2.g, 2);
                cybVar.X.e(jvbVar2.f, 1);
                p pVar = cybVar.X;
                int i5 = jvbVar2.e;
                if (i5 == 0) {
                    i5 = jvbVar2.c;
                }
                pVar.e(i5, 0);
                cybVar.M0[1].b(0, jvbVar2.e);
                cybVar.M0[1].b(1, jvbVar2.f);
                cybVar.M0[1].b(2, jvbVar2.g);
                cybVar.M0[1].b(3, jvbVar2.h);
                lvb.r1(true, true);
                cybVar.w0.l1();
                return;
        }
    }
}
