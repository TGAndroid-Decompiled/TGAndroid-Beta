package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.q;
public final class hac implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final hbc c;

    public hac(hbc hbcVar, byte b) {
        this.a = b;
        this.c = hbcVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hbc hbcVar = this.c;
        switch (b) {
            case 0:
                hbcVar.K0.setRotation(this.b);
                this.b -= 45;
                hbcVar.K0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(m93.g).start();
                xac[] xacVarArr = hbcVar.B0;
                xac xacVar = xacVarArr[0];
                if (xacVar != null) {
                    Drawable background = xacVar.getBackground();
                    if (background instanceof dv7) {
                        ((dv7) background).y(false);
                    } else {
                        j8c j8cVar = hbcVar.w;
                        if (hbcVar.b == 2) {
                            hbcVar.m1 += 45;
                            while (true) {
                                int i = hbcVar.m1;
                                if (i >= 360) {
                                    hbcVar.m1 = i - 360;
                                } else {
                                    hbcVar.n1(hbcVar.e1, 0, true);
                                }
                            }
                        } else if (j8cVar != null) {
                            j8cVar.n += 45;
                            while (true) {
                                int i2 = j8cVar.n;
                                if (i2 >= 360) {
                                    j8cVar.n = i2 - 360;
                                } else {
                                    l8c.s1(false, false);
                                }
                            }
                        }
                    }
                }
                xac xacVar2 = xacVarArr[1];
                if (xacVar2 != null) {
                    Drawable background2 = xacVar2.getBackground();
                    if (background2 instanceof dv7) {
                        ((dv7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                z7c z7cVar = hbcVar.W;
                hbcVar.L0.setRotation(this.b);
                this.b -= 45;
                hbcVar.L0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(m93.g).start();
                j8c j8cVar2 = hbcVar.w;
                if (j8cVar2.i) {
                    if (z7cVar.j() != null) {
                        z7cVar.j().y(false);
                        return;
                    }
                    return;
                }
                int i3 = j8cVar2.h;
                int i4 = j8cVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = j8cVar2.c;
                    }
                    j8cVar2.e = j8cVar2.f;
                    j8cVar2.f = j8cVar2.g;
                    j8cVar2.g = i3;
                    j8cVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = j8cVar2.c;
                    }
                    j8cVar2.e = j8cVar2.f;
                    j8cVar2.f = j8cVar2.g;
                    j8cVar2.g = i4;
                }
                hbcVar.a0.e(i3, 3);
                hbcVar.a0.e(j8cVar2.g, 2);
                hbcVar.a0.e(j8cVar2.f, 1);
                q qVar = hbcVar.a0;
                int i5 = j8cVar2.e;
                if (i5 == 0) {
                    i5 = j8cVar2.c;
                }
                qVar.e(i5, 0);
                hbcVar.P0[1].b(0, j8cVar2.e);
                hbcVar.P0[1].b(1, j8cVar2.f);
                hbcVar.P0[1].b(2, j8cVar2.g);
                hbcVar.P0[1].b(3, j8cVar2.h);
                l8c.s1(true, true);
                hbcVar.z0.n1();
                return;
        }
    }
}
