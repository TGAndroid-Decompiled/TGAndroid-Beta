package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class f7a extends sd9 {
    public final g8a c;

    public f7a(g8a g8aVar) {
        this.c = g8aVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        g8a g8aVar = this.c;
        if (i == g8aVar.a) {
            return 7;
        }
        if (i < g8aVar.b || i >= g8aVar.c) {
            if (i < g8aVar.d || i >= g8aVar.e) {
                if (i >= g8aVar.F && i < g8aVar.G) {
                    return 1;
                }
                if (i < g8aVar.r || i >= g8aVar.s) {
                    if (g8aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (g8aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == g8aVar.w) {
                        return 6;
                    }
                    if (g8aVar.x0.indexOfKey(i) < 0 && i != g8aVar.f && i != g8aVar.E && i != g8aVar.n && i != g8aVar.h && i != g8aVar.y) {
                        if (i == g8aVar.x) {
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
    public final void t(defpackage.ue9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7a.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        v79 v79Var;
        int o;
        g8a g8aVar = this.c;
        int i2 = g8aVar.a0;
        hvb hvbVar = g8aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = g8aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            v79Var = new l7a(g8aVar, context, z);
        } else if (i == 2) {
            v79Var = new ImageView(g8aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = g8aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (g8aVar.h1) {
                    o = lvb.v(g8aVar.g1, lvb.p1(0.4f, lvb.w0(null, lvb.d6, false)));
                } else {
                    o = mo2.o(lvb.w0(null, lvb.Lf, false), 99);
                }
                if (g8aVar.h1) {
                    textView.setBackground(lvb.b0(pl.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = lvb.b0(pl.M(11.0f), o);
                    fwb g = jwb.g(lvb.Lf, 99);
                    textView.setBackground(b0);
                    jwb.j(textView, b0, g, null, null);
                }
                textView.setTypeface(pl.o());
                textView.setPadding(pl.M(4.0f), pl.M(1.66f), pl.M(4.0f), pl.M(2.0f));
                frameLayout.addView(textView, j0f.e(-2, -2, 17));
                v79Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(g8aVar.getContext());
                aj ajVar = new aj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = ajVar;
                ajVar.b(0.3f, 250L, j63.h);
                ajVar.setTextSize(pl.M(14.0f));
                ajVar.setTypeface(pl.o());
                jwb.U(ajVar, lvb.Ji, hvbVar);
                ajVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = lvb.Fi;
                fg0 e = dvb.e(lvb.v0(i3, hvbVar), 8.0f);
                fwb M = jwb.M(i3);
                fwb e2 = jwb.e(i3);
                frameLayout3.setBackground(e);
                jwb.j(frameLayout3, e, M, e2, hvbVar);
                frameLayout3.addView(ajVar, j0f.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, j0f.c(-1.0f, -1));
                dr8 dr8Var = new dr8(hvbVar, frameLayout2.getContext(), false);
                frameLayout2.c = dr8Var;
                dr8Var.setIcon(2131624312);
                frameLayout2.addView(dr8Var, j0f.c(-1.0f, -1));
                v79Var = frameLayout2;
            } else if (i == 6) {
                v79 v79Var2 = new v79(g8aVar.getContext(), (byte) 1);
                v79Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    v79Var2.setText(ag6.M0(2131745320, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    v79Var2.setText(ag6.M0(2131746054, null));
                } else {
                    v79Var2.setText(ag6.M0(2131751133, null));
                }
                v79Var2.setGravity(17);
                jwb.X(v79Var2, lvb.y6, hvbVar);
                v79Var = v79Var2;
            } else if (i == 7) {
                View cn4Var = new cn4(g8aVar.getContext(), 52, (byte) 0);
                cn4Var.setTag("searchbox");
                v79Var = cn4Var;
            } else {
                v79Var = new p7a(g8aVar, g8aVar.getContext());
            }
        } else {
            p7a p7aVar = new p7a(g8aVar, g8aVar.getContext());
            if (i == 8) {
                p7aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(p7aVar);
                p7aVar.h = imageReceiver;
                p7aVar.r = imageReceiver;
                imageReceiver.g0(g8aVar.O);
                g8aVar.P = p7aVar;
                p7aVar.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            }
            v79Var = p7aVar;
        }
        if (g8aVar.g()) {
            v79Var.setScaleX(0.0f);
            v79Var.setScaleY(0.0f);
        }
        return new ue9(v79Var);
    }
}
