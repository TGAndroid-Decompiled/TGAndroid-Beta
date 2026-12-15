package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class k9a extends cg9 {
    public final maa c;

    public k9a(maa maaVar) {
        this.c = maaVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
        maa maaVar = this.c;
        if (i == maaVar.a) {
            return 7;
        }
        if (i < maaVar.b || i >= maaVar.c) {
            if (i < maaVar.d || i >= maaVar.e) {
                if (i >= maaVar.F && i < maaVar.G) {
                    return 1;
                }
                if (i < maaVar.r || i >= maaVar.s) {
                    if (maaVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (maaVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == maaVar.w) {
                        return 6;
                    }
                    if (maaVar.x0.indexOfKey(i) < 0 && i != maaVar.f && i != maaVar.E && i != maaVar.n && i != maaVar.h && i != maaVar.y) {
                        if (i == maaVar.x) {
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
    public final void t(defpackage.eh9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9a.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        ea9 ea9Var;
        int o;
        maa maaVar = this.c;
        int i2 = maaVar.a0;
        yxb yxbVar = maaVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = maaVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            ea9Var = new q9a(maaVar, context, z);
        } else if (i == 2) {
            ea9Var = new ImageView(maaVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = maaVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (maaVar.h1) {
                    o = cyb.s(maaVar.g1, cyb.p1(0.4f, cyb.v0(null, cyb.X5, false)));
                } else {
                    o = hp2.o(cyb.v0(null, cyb.Ff, false), 99);
                }
                if (maaVar.h1) {
                    textView.setBackground(cyb.Y(bm.M(11.0f), o));
                } else {
                    ShapeDrawable Y = cyb.Y(bm.M(11.0f), o);
                    azb g = ezb.g(cyb.Ff, 99);
                    textView.setBackground(Y);
                    ezb.j(textView, Y, g, null, null);
                }
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
                frameLayout.addView(textView, h3f.e(-2, -2, 17));
                ea9Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(maaVar.getContext());
                mj mjVar = new mj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = mjVar;
                mjVar.b(0.3f, 250L, f73.h);
                mjVar.setTextSize(bm.M(14.0f));
                mjVar.setTypeface(bm.o());
                ezb.U(mjVar, cyb.Bi, yxbVar);
                mjVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = cyb.xi;
                wv9 e = uxb.e(cyb.u0(i3, yxbVar), 8.0f);
                azb M = ezb.M(i3);
                azb e2 = ezb.e(i3);
                frameLayout3.setBackground(e);
                ezb.j(frameLayout3, e, M, e2, yxbVar);
                frameLayout3.addView(mjVar, h3f.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, h3f.c(-1.0f, -1));
                it8 it8Var = new it8(yxbVar, frameLayout2.getContext(), false);
                frameLayout2.c = it8Var;
                it8Var.setIcon(2131624313);
                frameLayout2.addView(it8Var, h3f.c(-1.0f, -1));
                ea9Var = frameLayout2;
            } else if (i == 6) {
                ea9 ea9Var2 = new ea9(maaVar.getContext(), (byte) 1);
                ea9Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    ea9Var2.setText(hi6.M0(2131745282, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    ea9Var2.setText(hi6.M0(2131746022, null));
                } else {
                    ea9Var2.setText(hi6.M0(2131751135, null));
                }
                ea9Var2.setGravity(17);
                ezb.X(ea9Var2, cyb.s6, yxbVar);
                ea9Var = ea9Var2;
            } else if (i == 7) {
                View xn4Var = new xn4(maaVar.getContext(), 52, (byte) 0);
                xn4Var.setTag("searchbox");
                ea9Var = xn4Var;
            } else {
                ea9Var = new u9a(maaVar, maaVar.getContext());
            }
        } else {
            u9a u9aVar = new u9a(maaVar, maaVar.getContext());
            if (i == 8) {
                u9aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(u9aVar);
                u9aVar.h = imageReceiver;
                u9aVar.r = imageReceiver;
                imageReceiver.g0(maaVar.O);
                maaVar.P = u9aVar;
                u9aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            ea9Var = u9aVar;
        }
        if (maaVar.g()) {
            ea9Var.setScaleX(0.0f);
            ea9Var.setScaleY(0.0f);
        }
        return new eh9(ea9Var);
    }
}
