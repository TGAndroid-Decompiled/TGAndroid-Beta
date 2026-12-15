package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class n9a extends fg9 {
    public final paa c;

    public n9a(paa paaVar) {
        this.c = paaVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i == 2 || i == 1 || i == 3 || i == 8) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.v0;
    }

    @Override
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override
    public final int d(int i) {
        paa paaVar = this.c;
        if (i == paaVar.a) {
            return 7;
        }
        if (i < paaVar.b || i >= paaVar.c) {
            if (i < paaVar.d || i >= paaVar.e) {
                if (i >= paaVar.F && i < paaVar.G) {
                    return 1;
                }
                if (i < paaVar.r || i >= paaVar.s) {
                    if (paaVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (paaVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == paaVar.w) {
                        return 6;
                    }
                    if (paaVar.x0.indexOfKey(i) < 0 && i != paaVar.f && i != paaVar.E && i != paaVar.n && i != paaVar.h && i != paaVar.y) {
                        if (i == paaVar.x) {
                            return 8;
                        }
                        return 3;
                    }
                    return 0;
                }
                return 3;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.hh9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n9a.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        ha9 ha9Var;
        int o;
        paa paaVar = this.c;
        int i2 = paaVar.a0;
        cyb cybVar = paaVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = paaVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            ha9Var = new t9a(paaVar, context, z);
        } else if (i == 2) {
            ha9Var = new ImageView(paaVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = paaVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (paaVar.h1) {
                    o = gyb.s(paaVar.g1, gyb.p1(0.4f, gyb.v0(null, gyb.X5, false)));
                } else {
                    o = hp2.o(gyb.v0(null, gyb.Ff, false), 99);
                }
                if (paaVar.h1) {
                    textView.setBackground(gyb.Y(bm.M(11.0f), o));
                } else {
                    ShapeDrawable Y = gyb.Y(bm.M(11.0f), o);
                    ezb g = izb.g(gyb.Ff, 99);
                    textView.setBackground(Y);
                    izb.j(textView, Y, g, null, null);
                }
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
                frameLayout.addView(textView, l3f.e(-2, -2, 17));
                ha9Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(paaVar.getContext());
                mj mjVar = new mj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = mjVar;
                mjVar.b(0.3f, 250L, f73.h);
                mjVar.setTextSize(bm.M(14.0f));
                mjVar.setTypeface(bm.o());
                izb.U(mjVar, gyb.Bi, cybVar);
                mjVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = gyb.xi;
                zv9 e = yxb.e(gyb.u0(i3, cybVar), 8.0f);
                ezb M = izb.M(i3);
                ezb e2 = izb.e(i3);
                frameLayout3.setBackground(e);
                izb.j(frameLayout3, e, M, e2, cybVar);
                frameLayout3.addView(mjVar, l3f.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, l3f.c(-1.0f, -1));
                lt8 lt8Var = new lt8(cybVar, frameLayout2.getContext(), false);
                frameLayout2.c = lt8Var;
                lt8Var.setIcon(2131624313);
                frameLayout2.addView(lt8Var, l3f.c(-1.0f, -1));
                ha9Var = frameLayout2;
            } else if (i == 6) {
                ha9 ha9Var2 = new ha9(paaVar.getContext(), (byte) 1);
                ha9Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    ha9Var2.setText(ki6.M0(2131745282, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    ha9Var2.setText(ki6.M0(2131746022, null));
                } else {
                    ha9Var2.setText(ki6.M0(2131751135, null));
                }
                ha9Var2.setGravity(17);
                izb.X(ha9Var2, gyb.s6, cybVar);
                ha9Var = ha9Var2;
            } else if (i == 7) {
                View yn4Var = new yn4(paaVar.getContext(), 52, (byte) 0);
                yn4Var.setTag("searchbox");
                ha9Var = yn4Var;
            } else {
                ha9Var = new x9a(paaVar, paaVar.getContext());
            }
        } else {
            x9a x9aVar = new x9a(paaVar, paaVar.getContext());
            if (i == 8) {
                x9aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(x9aVar);
                x9aVar.h = imageReceiver;
                x9aVar.r = imageReceiver;
                imageReceiver.g0(paaVar.O);
                paaVar.P = x9aVar;
                x9aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            ha9Var = x9aVar;
        }
        if (paaVar.g()) {
            ha9Var.setScaleX(0.0f);
            ha9Var.setScaleY(0.0f);
        }
        return new hh9(ha9Var);
    }
}
