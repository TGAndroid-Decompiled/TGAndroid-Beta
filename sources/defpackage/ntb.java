package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class ntb implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final nub c;

    public ntb(nub nubVar, byte b) {
        this.a = b;
        this.c = nubVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nub nubVar = this.c;
        switch (b) {
            case 0:
                nubVar.H0.setRotation(this.b);
                this.b -= 45;
                nubVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(v43.g).start();
                dub[] dubVarArr = nubVar.y0;
                dub dubVar = dubVarArr[0];
                if (dubVar != null) {
                    Drawable background = dubVar.getBackground();
                    if (background instanceof sj7) {
                        ((sj7) background).v(false);
                    } else {
                        vrb vrbVar = nubVar.w;
                        if (nubVar.b == 2) {
                            nubVar.j1 += 45;
                            while (true) {
                                int i = nubVar.j1;
                                if (i >= 360) {
                                    nubVar.j1 = i - 360;
                                } else {
                                    nubVar.e1(nubVar.b1, 0, true);
                                }
                            }
                        } else if (vrbVar != null) {
                            vrbVar.n += 45;
                            while (true) {
                                int i2 = vrbVar.n;
                                if (i2 >= 360) {
                                    vrbVar.n = i2 - 360;
                                } else {
                                    xrb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                dub dubVar2 = dubVarArr[1];
                if (dubVar2 != null) {
                    Drawable background2 = dubVar2.getBackground();
                    if (background2 instanceof sj7) {
                        ((sj7) background2).v(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                lrb lrbVar = nubVar.T;
                nubVar.I0.setRotation(this.b);
                this.b -= 45;
                nubVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(v43.g).start();
                vrb vrbVar2 = nubVar.w;
                if (vrbVar2.i) {
                    if (lrbVar.j() != null) {
                        lrbVar.j().v(false);
                        return;
                    }
                    return;
                }
                int i3 = vrbVar2.h;
                int i4 = vrbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = vrbVar2.c;
                    }
                    vrbVar2.e = vrbVar2.f;
                    vrbVar2.f = vrbVar2.g;
                    vrbVar2.g = i3;
                    vrbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = vrbVar2.c;
                    }
                    vrbVar2.e = vrbVar2.f;
                    vrbVar2.f = vrbVar2.g;
                    vrbVar2.g = i4;
                }
                nubVar.X.e(i3, 3);
                nubVar.X.e(vrbVar2.g, 2);
                nubVar.X.e(vrbVar2.f, 1);
                p pVar = nubVar.X;
                int i5 = vrbVar2.e;
                if (i5 == 0) {
                    i5 = vrbVar2.c;
                }
                pVar.e(i5, 0);
                nubVar.M0[1].b(0, vrbVar2.e);
                nubVar.M0[1].b(1, vrbVar2.f);
                nubVar.M0[1].b(2, vrbVar2.g);
                nubVar.M0[1].b(3, vrbVar2.h);
                xrb.r1(true, true);
                nubVar.w0.k1();
                return;
        }
    }
}
