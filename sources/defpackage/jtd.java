package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.q;
public final class jtd implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final jud c;

    public jtd(jud judVar, byte b) {
        this.a = b;
        this.c = judVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jud judVar = this.c;
        switch (b) {
            case 0:
                judVar.K0.setRotation(this.b);
                this.b -= 45;
                judVar.K0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(d93.g).start();
                ztd[] ztdVarArr = judVar.B0;
                ztd ztdVar = ztdVarArr[0];
                if (ztdVar != null) {
                    Drawable background = ztdVar.getBackground();
                    if (background instanceof zu7) {
                        ((zu7) background).y(false);
                    } else {
                        mrd mrdVar = judVar.w;
                        if (judVar.b == 2) {
                            judVar.m1 += 45;
                            while (true) {
                                int i = judVar.m1;
                                if (i >= 360) {
                                    judVar.m1 = i - 360;
                                } else {
                                    judVar.n1(judVar.e1, 0, true);
                                }
                            }
                        } else if (mrdVar != null) {
                            mrdVar.n += 45;
                            while (true) {
                                int i2 = mrdVar.n;
                                if (i2 >= 360) {
                                    mrdVar.n = i2 - 360;
                                } else {
                                    ord.s1(false, false);
                                }
                            }
                        }
                    }
                }
                ztd ztdVar2 = ztdVarArr[1];
                if (ztdVar2 != null) {
                    Drawable background2 = ztdVar2.getBackground();
                    if (background2 instanceof zu7) {
                        ((zu7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                crd crdVar = judVar.W;
                judVar.L0.setRotation(this.b);
                this.b -= 45;
                judVar.L0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(d93.g).start();
                mrd mrdVar2 = judVar.w;
                if (mrdVar2.i) {
                    if (crdVar.j() != null) {
                        crdVar.j().y(false);
                        return;
                    }
                    return;
                }
                int i3 = mrdVar2.h;
                int i4 = mrdVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = mrdVar2.c;
                    }
                    mrdVar2.e = mrdVar2.f;
                    mrdVar2.f = mrdVar2.g;
                    mrdVar2.g = i3;
                    mrdVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = mrdVar2.c;
                    }
                    mrdVar2.e = mrdVar2.f;
                    mrdVar2.f = mrdVar2.g;
                    mrdVar2.g = i4;
                }
                judVar.a0.e(i3, 3);
                judVar.a0.e(mrdVar2.g, 2);
                judVar.a0.e(mrdVar2.f, 1);
                q qVar = judVar.a0;
                int i5 = mrdVar2.e;
                if (i5 == 0) {
                    i5 = mrdVar2.c;
                }
                qVar.e(i5, 0);
                judVar.P0[1].b(0, mrdVar2.e);
                judVar.P0[1].b(1, mrdVar2.f);
                judVar.P0[1].b(2, mrdVar2.g);
                judVar.P0[1].b(3, mrdVar2.h);
                ord.s1(true, true);
                judVar.z0.n1();
                return;
        }
    }
}
