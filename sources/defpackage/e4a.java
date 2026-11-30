package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class e4a extends qa9 {
    public final f5a c;

    public e4a(f5a f5aVar) {
        this.c = f5aVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
        f5a f5aVar = this.c;
        if (i == f5aVar.a) {
            return 7;
        }
        if (i < f5aVar.b || i >= f5aVar.c) {
            if (i < f5aVar.d || i >= f5aVar.e) {
                if (i >= f5aVar.F && i < f5aVar.G) {
                    return 1;
                }
                if (i < f5aVar.r || i >= f5aVar.s) {
                    if (f5aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (f5aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == f5aVar.w) {
                        return 6;
                    }
                    if (f5aVar.x0.indexOfKey(i) < 0 && i != f5aVar.f && i != f5aVar.E && i != f5aVar.n && i != f5aVar.h && i != f5aVar.y) {
                        if (i == f5aVar.x) {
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
    public final void t(defpackage.ub9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e4a.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        q49 q49Var;
        int o;
        f5a f5aVar = this.c;
        int i2 = f5aVar.a0;
        trb trbVar = f5aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = f5aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            q49Var = new k4a(f5aVar, context, z);
        } else if (i == 2) {
            q49Var = new ImageView(f5aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = f5aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (f5aVar.h1) {
                    o = xrb.v(f5aVar.g1, xrb.p1(0.4f, xrb.w0(null, xrb.d6, false)));
                } else {
                    o = fn2.o(xrb.w0(null, xrb.Lf, false), 99);
                }
                if (f5aVar.h1) {
                    textView.setBackground(xrb.b0(hl.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = xrb.b0(hl.M(11.0f), o);
                    rsb g = vsb.g(xrb.Lf, 99);
                    textView.setBackground(b0);
                    vsb.j(textView, b0, g, null, null);
                }
                textView.setTypeface(hl.o());
                textView.setPadding(hl.M(4.0f), hl.M(1.66f), hl.M(4.0f), hl.M(2.0f));
                frameLayout.addView(textView, rwe.e(-2, -2, 17));
                q49Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(f5aVar.getContext());
                si siVar = new si(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = siVar;
                siVar.b(0.3f, 250L, v43.h);
                siVar.setTextSize(hl.M(14.0f));
                siVar.setTypeface(hl.o());
                vsb.U(siVar, xrb.Ji, trbVar);
                siVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = xrb.Fi;
                hf0 e = prb.e(xrb.v0(i3, trbVar), 8.0f);
                rsb M = vsb.M(i3);
                rsb e2 = vsb.e(i3);
                frameLayout3.setBackground(e);
                vsb.j(frameLayout3, e, M, e2, trbVar);
                frameLayout3.addView(siVar, rwe.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, rwe.c(-1.0f, -1));
                zn8 zn8Var = new zn8(trbVar, frameLayout2.getContext(), false);
                frameLayout2.c = zn8Var;
                zn8Var.setIcon(2131624312);
                frameLayout2.addView(zn8Var, rwe.c(-1.0f, -1));
                q49Var = frameLayout2;
            } else if (i == 6) {
                q49 q49Var2 = new q49(f5aVar.getContext(), (byte) 1);
                q49Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    q49Var2.setText(xd6.M0(2131745368, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    q49Var2.setText(xd6.M0(2131746099, null));
                } else {
                    q49Var2.setText(xd6.M0(2131751133, null));
                }
                q49Var2.setGravity(17);
                vsb.X(q49Var2, xrb.y6, trbVar);
                q49Var = q49Var2;
            } else if (i == 7) {
                View bl4Var = new bl4(f5aVar.getContext(), 52, (byte) 0);
                bl4Var.setTag("searchbox");
                q49Var = bl4Var;
            } else {
                q49Var = new o4a(f5aVar, f5aVar.getContext());
            }
        } else {
            o4a o4aVar = new o4a(f5aVar, f5aVar.getContext());
            if (i == 8) {
                o4aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(o4aVar);
                o4aVar.h = imageReceiver;
                o4aVar.r = imageReceiver;
                imageReceiver.g0(f5aVar.O);
                f5aVar.P = o4aVar;
                o4aVar.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
            }
            q49Var = o4aVar;
        }
        if (f5aVar.g()) {
            q49Var.setScaleX(0.0f);
            q49Var.setScaleY(0.0f);
        }
        return new ub9(q49Var);
    }
}
