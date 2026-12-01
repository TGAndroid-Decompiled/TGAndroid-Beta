package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class d5a extends pb9 {
    public final e6a c;

    public d5a(e6a e6aVar) {
        this.c = e6aVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
        e6a e6aVar = this.c;
        if (i == e6aVar.a) {
            return 7;
        }
        if (i < e6aVar.b || i >= e6aVar.c) {
            if (i < e6aVar.d || i >= e6aVar.e) {
                if (i >= e6aVar.F && i < e6aVar.G) {
                    return 1;
                }
                if (i < e6aVar.r || i >= e6aVar.s) {
                    if (e6aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (e6aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == e6aVar.w) {
                        return 6;
                    }
                    if (e6aVar.x0.indexOfKey(i) < 0 && i != e6aVar.f && i != e6aVar.E && i != e6aVar.n && i != e6aVar.h && i != e6aVar.y) {
                        if (i == e6aVar.x) {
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
    public final void t(defpackage.vc9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5a.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        p59 p59Var;
        int o;
        e6a e6aVar = this.c;
        int i2 = e6aVar.a0;
        vsb vsbVar = e6aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = e6aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            p59Var = new j5a(e6aVar, context, z);
        } else if (i == 2) {
            p59Var = new ImageView(e6aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = e6aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (e6aVar.h1) {
                    o = zsb.v(e6aVar.g1, zsb.p1(0.4f, zsb.w0(null, zsb.d6, false)));
                } else {
                    o = yn2.o(zsb.w0(null, zsb.Lf, false), 99);
                }
                if (e6aVar.h1) {
                    textView.setBackground(zsb.b0(gl.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = zsb.b0(gl.M(11.0f), o);
                    ttb g = xtb.g(zsb.Lf, 99);
                    textView.setBackground(b0);
                    xtb.j(textView, b0, g, null, null);
                }
                textView.setTypeface(gl.o());
                textView.setPadding(gl.M(4.0f), gl.M(1.66f), gl.M(4.0f), gl.M(2.0f));
                frameLayout.addView(textView, rxe.e(-2, -2, 17));
                p59Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(e6aVar.getContext());
                ri riVar = new ri(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = riVar;
                riVar.b(0.3f, 250L, q53.h);
                riVar.setTextSize(gl.M(14.0f));
                riVar.setTypeface(gl.o());
                xtb.U(riVar, zsb.Ji, vsbVar);
                riVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = zsb.Fi;
                rf0 e = rsb.e(zsb.v0(i3, vsbVar), 8.0f);
                ttb M = xtb.M(i3);
                ttb e2 = xtb.e(i3);
                frameLayout3.setBackground(e);
                xtb.j(frameLayout3, e, M, e2, vsbVar);
                frameLayout3.addView(riVar, rxe.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, rxe.c(-1.0f, -1));
                bp8 bp8Var = new bp8(vsbVar, frameLayout2.getContext(), false);
                frameLayout2.c = bp8Var;
                bp8Var.setIcon(2131624312);
                frameLayout2.addView(bp8Var, rxe.c(-1.0f, -1));
                p59Var = frameLayout2;
            } else if (i == 6) {
                p59 p59Var2 = new p59(e6aVar.getContext(), (byte) 1);
                p59Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    p59Var2.setText(ue6.M0(2131745368, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    p59Var2.setText(ue6.M0(2131746099, null));
                } else {
                    p59Var2.setText(ue6.M0(2131751133, null));
                }
                p59Var2.setGravity(17);
                xtb.X(p59Var2, zsb.y6, vsbVar);
                p59Var = p59Var2;
            } else if (i == 7) {
                View yl4Var = new yl4(e6aVar.getContext(), 52, (byte) 0);
                yl4Var.setTag("searchbox");
                p59Var = yl4Var;
            } else {
                p59Var = new n5a(e6aVar, e6aVar.getContext());
            }
        } else {
            n5a n5aVar = new n5a(e6aVar, e6aVar.getContext());
            if (i == 8) {
                n5aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(n5aVar);
                n5aVar.h = imageReceiver;
                n5aVar.r = imageReceiver;
                imageReceiver.g0(e6aVar.O);
                e6aVar.P = n5aVar;
                n5aVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            }
            p59Var = n5aVar;
        }
        if (e6aVar.g()) {
            p59Var.setScaleX(0.0f);
            p59Var.setScaleY(0.0f);
        }
        return new vc9(p59Var);
    }
}
