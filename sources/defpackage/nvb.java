package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class nvb implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final nwb c;

    public nvb(nwb nwbVar, byte b) {
        this.a = b;
        this.c = nwbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nwb nwbVar = this.c;
        switch (b) {
            case 0:
                nwbVar.H0.setRotation(this.b);
                this.b -= 45;
                nwbVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(j63.g).start();
                dwb[] dwbVarArr = nwbVar.y0;
                dwb dwbVar = dwbVarArr[0];
                if (dwbVar != null) {
                    Drawable background = dwbVar.getBackground();
                    if (background instanceof nl7) {
                        ((nl7) background).x(false);
                    } else {
                        vtb vtbVar = nwbVar.w;
                        if (nwbVar.b == 2) {
                            nwbVar.j1 += 45;
                            while (true) {
                                int i = nwbVar.j1;
                                if (i >= 360) {
                                    nwbVar.j1 = i - 360;
                                } else {
                                    nwbVar.f1(nwbVar.b1, 0, true);
                                }
                            }
                        } else if (vtbVar != null) {
                            vtbVar.n += 45;
                            while (true) {
                                int i2 = vtbVar.n;
                                if (i2 >= 360) {
                                    vtbVar.n = i2 - 360;
                                } else {
                                    xtb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                dwb dwbVar2 = dwbVarArr[1];
                if (dwbVar2 != null) {
                    Drawable background2 = dwbVar2.getBackground();
                    if (background2 instanceof nl7) {
                        ((nl7) background2).x(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                ktb ktbVar = nwbVar.T;
                nwbVar.I0.setRotation(this.b);
                this.b -= 45;
                nwbVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(j63.g).start();
                vtb vtbVar2 = nwbVar.w;
                if (vtbVar2.i) {
                    if (ktbVar.j() != null) {
                        ktbVar.j().x(false);
                        return;
                    }
                    return;
                }
                int i3 = vtbVar2.h;
                int i4 = vtbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = vtbVar2.c;
                    }
                    vtbVar2.e = vtbVar2.f;
                    vtbVar2.f = vtbVar2.g;
                    vtbVar2.g = i3;
                    vtbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = vtbVar2.c;
                    }
                    vtbVar2.e = vtbVar2.f;
                    vtbVar2.f = vtbVar2.g;
                    vtbVar2.g = i4;
                }
                nwbVar.X.e(i3, 3);
                nwbVar.X.e(vtbVar2.g, 2);
                nwbVar.X.e(vtbVar2.f, 1);
                p pVar = nwbVar.X;
                int i5 = vtbVar2.e;
                if (i5 == 0) {
                    i5 = vtbVar2.c;
                }
                pVar.e(i5, 0);
                nwbVar.M0[1].b(0, vtbVar2.e);
                nwbVar.M0[1].b(1, vtbVar2.f);
                nwbVar.M0[1].b(2, vtbVar2.g);
                nwbVar.M0[1].b(3, vtbVar2.h);
                xtb.r1(true, true);
                nwbVar.w0.m1();
                return;
        }
    }
}
