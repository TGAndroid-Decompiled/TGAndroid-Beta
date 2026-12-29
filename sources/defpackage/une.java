package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.q;
public final class une implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final ooe c;

    public une(ooe ooeVar, byte b) {
        this.a = b;
        this.c = ooeVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ooe ooeVar = this.c;
        switch (b) {
            case 0:
                ooeVar.K0.setRotation(this.b);
                this.b -= 45;
                ooeVar.K0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(i63.g).start();
                foe[] foeVarArr = ooeVar.B0;
                foe foeVar = foeVarArr[0];
                if (foeVar != null) {
                    Drawable background = foeVar.getBackground();
                    if (background instanceof bp7) {
                        ((bp7) background).y(false);
                    } else {
                        wle wleVar = ooeVar.w;
                        if (ooeVar.b == 2) {
                            ooeVar.m1 += 45;
                            while (true) {
                                int i = ooeVar.m1;
                                if (i >= 360) {
                                    ooeVar.m1 = i - 360;
                                } else {
                                    ooeVar.n1(ooeVar.e1, 0, true);
                                }
                            }
                        } else if (wleVar != null) {
                            wleVar.n += 45;
                            while (true) {
                                int i2 = wleVar.n;
                                if (i2 >= 360) {
                                    wleVar.n = i2 - 360;
                                } else {
                                    yle.s1(false, false);
                                }
                            }
                        }
                    }
                }
                foe foeVar2 = foeVarArr[1];
                if (foeVar2 != null) {
                    Drawable background2 = foeVar2.getBackground();
                    if (background2 instanceof bp7) {
                        ((bp7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                mle mleVar = ooeVar.W;
                ooeVar.L0.setRotation(this.b);
                this.b -= 45;
                ooeVar.L0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(i63.g).start();
                wle wleVar2 = ooeVar.w;
                if (wleVar2.i) {
                    if (mleVar.j() != null) {
                        mleVar.j().y(false);
                        return;
                    }
                    return;
                }
                int i3 = wleVar2.h;
                int i4 = wleVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = wleVar2.c;
                    }
                    wleVar2.e = wleVar2.f;
                    wleVar2.f = wleVar2.g;
                    wleVar2.g = i3;
                    wleVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = wleVar2.c;
                    }
                    wleVar2.e = wleVar2.f;
                    wleVar2.f = wleVar2.g;
                    wleVar2.g = i4;
                }
                ooeVar.a0.e(i3, 3);
                ooeVar.a0.e(wleVar2.g, 2);
                ooeVar.a0.e(wleVar2.f, 1);
                q qVar = ooeVar.a0;
                int i5 = wleVar2.e;
                if (i5 == 0) {
                    i5 = wleVar2.c;
                }
                qVar.e(i5, 0);
                ooeVar.P0[1].b(0, wleVar2.e);
                ooeVar.P0[1].b(1, wleVar2.f);
                ooeVar.P0[1].b(2, wleVar2.g);
                ooeVar.P0[1].b(3, wleVar2.h);
                yle.s1(true, true);
                ooeVar.z0.n1();
                return;
        }
    }
}
