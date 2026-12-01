package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class uub implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final uvb c;

    public uub(uvb uvbVar, byte b) {
        this.a = b;
        this.c = uvbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uvb uvbVar = this.c;
        switch (b) {
            case 0:
                uvbVar.H0.setRotation(this.b);
                this.b -= 45;
                uvbVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(q53.g).start();
                kvb[] kvbVarArr = uvbVar.y0;
                kvb kvbVar = kvbVarArr[0];
                if (kvbVar != null) {
                    Drawable background = kvbVar.getBackground();
                    if (background instanceof tk7) {
                        ((tk7) background).v(false);
                    } else {
                        ctb ctbVar = uvbVar.w;
                        if (uvbVar.b == 2) {
                            uvbVar.j1 += 45;
                            while (true) {
                                int i = uvbVar.j1;
                                if (i >= 360) {
                                    uvbVar.j1 = i - 360;
                                } else {
                                    uvbVar.f1(uvbVar.b1, 0, true);
                                }
                            }
                        } else if (ctbVar != null) {
                            ctbVar.n += 45;
                            while (true) {
                                int i2 = ctbVar.n;
                                if (i2 >= 360) {
                                    ctbVar.n = i2 - 360;
                                } else {
                                    etb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                kvb kvbVar2 = kvbVarArr[1];
                if (kvbVar2 != null) {
                    Drawable background2 = kvbVar2.getBackground();
                    if (background2 instanceof tk7) {
                        ((tk7) background2).v(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                ssb ssbVar = uvbVar.T;
                uvbVar.I0.setRotation(this.b);
                this.b -= 45;
                uvbVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(q53.g).start();
                ctb ctbVar2 = uvbVar.w;
                if (ctbVar2.i) {
                    if (ssbVar.j() != null) {
                        ssbVar.j().v(false);
                        return;
                    }
                    return;
                }
                int i3 = ctbVar2.h;
                int i4 = ctbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = ctbVar2.c;
                    }
                    ctbVar2.e = ctbVar2.f;
                    ctbVar2.f = ctbVar2.g;
                    ctbVar2.g = i3;
                    ctbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = ctbVar2.c;
                    }
                    ctbVar2.e = ctbVar2.f;
                    ctbVar2.f = ctbVar2.g;
                    ctbVar2.g = i4;
                }
                uvbVar.X.e(i3, 3);
                uvbVar.X.e(ctbVar2.g, 2);
                uvbVar.X.e(ctbVar2.f, 1);
                p pVar = uvbVar.X;
                int i5 = ctbVar2.e;
                if (i5 == 0) {
                    i5 = ctbVar2.c;
                }
                pVar.e(i5, 0);
                uvbVar.M0[1].b(0, ctbVar2.e);
                uvbVar.M0[1].b(1, ctbVar2.f);
                uvbVar.M0[1].b(2, ctbVar2.g);
                uvbVar.M0[1].b(3, ctbVar2.h);
                etb.r1(true, true);
                uvbVar.w0.l1();
                return;
        }
    }
}
