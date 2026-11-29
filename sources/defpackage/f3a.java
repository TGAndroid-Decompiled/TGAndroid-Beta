package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class f3a extends t99 {
    public final g4a c;

    public f3a(g4a g4aVar) {
        this.c = g4aVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        g4a g4aVar = this.c;
        if (i == g4aVar.a) {
            return 7;
        }
        if (i < g4aVar.b || i >= g4aVar.c) {
            if (i < g4aVar.d || i >= g4aVar.e) {
                if (i >= g4aVar.F && i < g4aVar.G) {
                    return 1;
                }
                if (i < g4aVar.r || i >= g4aVar.s) {
                    if (g4aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (g4aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == g4aVar.w) {
                        return 6;
                    }
                    if (g4aVar.x0.indexOfKey(i) < 0 && i != g4aVar.f && i != g4aVar.E && i != g4aVar.n && i != g4aVar.h && i != g4aVar.y) {
                        if (i == g4aVar.x) {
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
    public final void t(defpackage.xa9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f3a.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        r39 r39Var;
        int p;
        g4a g4aVar = this.c;
        int i2 = g4aVar.a0;
        wqb wqbVar = g4aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = g4aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            r39Var = new l3a(g4aVar, context, z);
        } else if (i == 2) {
            r39Var = new ImageView(g4aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = g4aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (g4aVar.h1) {
                    p = brb.v(g4aVar.g1, brb.p1(0.4f, brb.w0(null, brb.d6, false)));
                } else {
                    p = co2.p(brb.w0(null, brb.Lf, false), 99);
                }
                if (g4aVar.h1) {
                    textView.setBackground(brb.b0(hm.L(11.0f), p));
                } else {
                    ShapeDrawable b0 = brb.b0(hm.L(11.0f), p);
                    wrb g = asb.g(brb.Lf, 99);
                    textView.setBackground(b0);
                    asb.j(textView, b0, g, null, null);
                }
                textView.setTypeface(hm.o());
                textView.setPadding(hm.L(4.0f), hm.L(1.66f), hm.L(4.0f), hm.L(2.0f));
                frameLayout.addView(textView, dve.e(-2, -2, 17));
                r39Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(g4aVar.getContext());
                sj sjVar = new sj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = sjVar;
                sjVar.b(0.3f, 250L, r53.h);
                sjVar.setTextSize(hm.L(14.0f));
                sjVar.setTypeface(hm.o());
                asb.U(sjVar, brb.Ji, wqbVar);
                sjVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = brb.Fi;
                hg0 e = sqb.e(brb.v0(i3, wqbVar), 8.0f);
                wrb M = asb.M(i3);
                wrb e2 = asb.e(i3);
                frameLayout3.setBackground(e);
                asb.j(frameLayout3, e, M, e2, wqbVar);
                frameLayout3.addView(sjVar, dve.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, dve.c(-1.0f, -1));
                an8 an8Var = new an8(wqbVar, frameLayout2.getContext(), false);
                frameLayout2.c = an8Var;
                an8Var.setIcon(2131624310);
                frameLayout2.addView(an8Var, dve.c(-1.0f, -1));
                r39Var = frameLayout2;
            } else if (i == 6) {
                r39 r39Var2 = new r39(g4aVar.getContext(), (byte) 1);
                r39Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    r39Var2.setText(nd6.M0(2131745344, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    r39Var2.setText(nd6.M0(2131746075, null));
                } else {
                    r39Var2.setText(nd6.M0(2131751109, null));
                }
                r39Var2.setGravity(17);
                asb.X(r39Var2, brb.y6, wqbVar);
                r39Var = r39Var2;
            } else if (i == 7) {
                View el4Var = new el4(g4aVar.getContext(), 52, (byte) 0);
                el4Var.setTag("searchbox");
                r39Var = el4Var;
            } else {
                r39Var = new p3a(g4aVar, g4aVar.getContext());
            }
        } else {
            p3a p3aVar = new p3a(g4aVar, g4aVar.getContext());
            if (i == 8) {
                p3aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(p3aVar);
                p3aVar.h = imageReceiver;
                p3aVar.r = imageReceiver;
                imageReceiver.g0(g4aVar.O);
                g4aVar.P = p3aVar;
                p3aVar.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
            }
            r39Var = p3aVar;
        }
        if (g4aVar.g()) {
            r39Var.setScaleX(0.0f);
            r39Var.setScaleY(0.0f);
        }
        return new xa9(r39Var);
    }
}
