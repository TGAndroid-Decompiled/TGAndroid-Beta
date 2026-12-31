package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class p4a extends qb9 {
    public final q5a c;

    public p4a(q5a q5aVar) {
        this.c = q5aVar;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i == 2 || i == 1 || i == 3 || i == 8) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.y0;
    }

    @Override
    public final long c(int i) {
        return Math.abs(((Long) this.c.z0.get(i)).longValue());
    }

    @Override
    public final int d(int i) {
        q5a q5aVar = this.c;
        if (i == q5aVar.a) {
            return 7;
        }
        if (i < q5aVar.b || i >= q5aVar.c) {
            if (i < q5aVar.d || i >= q5aVar.e) {
                if (i >= q5aVar.I && i < q5aVar.J) {
                    return 1;
                }
                if (i < q5aVar.r || i >= q5aVar.s) {
                    if (q5aVar.C0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (q5aVar.D0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == q5aVar.w) {
                        return 6;
                    }
                    if (q5aVar.A0.indexOfKey(i) < 0 && i != q5aVar.f && i != q5aVar.H && i != q5aVar.n && i != q5aVar.h && i != q5aVar.y) {
                        if (i == q5aVar.x) {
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
    public final void t(defpackage.rc9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4a.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        s47 s47Var;
        int p;
        ValueAnimator valueAnimator;
        q5a q5aVar = this.c;
        int i2 = q5aVar.d0;
        wue wueVar = q5aVar.d1;
        boolean z = false;
        if (i == 0) {
            Context context = q5aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            s47Var = new v4a(q5aVar, context, z);
        } else if (i == 2) {
            s47Var = new ImageView(q5aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = q5aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (q5aVar.k1) {
                    p = ave.s(q5aVar.j1, ave.q1(0.4f, ave.v0(null, ave.X5, false)));
                } else {
                    p = en2.p(ave.v0(null, ave.Ff, false), 99);
                }
                if (q5aVar.k1) {
                    textView.setBackground(ave.Z(pm.M(11.0f), p));
                } else {
                    ShapeDrawable Z = ave.Z(pm.M(11.0f), p);
                    xve g = bwe.g(ave.Ff, 99);
                    textView.setBackground(Z);
                    bwe.j(textView, Z, g, null, null);
                }
                textView.setTypeface(pm.o());
                textView.setPadding(pm.M(4.0f), pm.M(1.66f), pm.M(4.0f), pm.M(2.0f));
                frameLayout.addView(textView, g2i.e(-2, -2, 17));
                s47Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(q5aVar.getContext());
                ek ekVar = new ek(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = ekVar;
                ekVar.b(0.3f, 250L, t43.h);
                ekVar.setTextSize(pm.M(14.0f));
                ekVar.setTypeface(pm.o());
                bwe.U(ekVar, ave.Bi, wueVar);
                ekVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = ave.xi;
                rq9 e = sue.e(ave.u0(i3, wueVar), 8.0f);
                xve M = bwe.M(i3);
                xve e2 = bwe.e(i3);
                frameLayout3.setBackground(e);
                bwe.j(frameLayout3, e, M, e2, wueVar);
                frameLayout3.addView(ekVar, g2i.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, g2i.c(-1.0f, -1));
                xp8 xp8Var = new xp8(wueVar, frameLayout2.getContext(), false);
                frameLayout2.c = xp8Var;
                xp8Var.setIcon(2131624327);
                frameLayout2.addView(xp8Var, g2i.c(-1.0f, -1));
                s47Var = frameLayout2;
            } else if (i == 6) {
                s47 s47Var2 = new s47(q5aVar.getContext(), (byte) 6);
                s47Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    s47Var2.setText(rf6.M0(2131745171, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    s47Var2.setText(rf6.M0(2131745911, null));
                } else {
                    s47Var2.setText(rf6.M0(2131751099, null));
                }
                s47Var2.setGravity(17);
                bwe.X(s47Var2, ave.s6, wueVar);
                s47Var = s47Var2;
            } else if (i == 7) {
                View gm4Var = new gm4(q5aVar.getContext(), 52, (byte) 0);
                gm4Var.setTag("searchbox");
                s47Var = gm4Var;
            } else {
                s47Var = new z4a(q5aVar, q5aVar.getContext());
            }
        } else {
            z4a z4aVar = new z4a(q5aVar, q5aVar.getContext());
            if (i == 8) {
                z4aVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(z4aVar);
                z4aVar.f = imageReceiver;
                z4aVar.n = imageReceiver;
                imageReceiver.e0(q5aVar.R);
                q5aVar.S = z4aVar;
                z4aVar.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            }
            s47Var = z4aVar;
        }
        if (q5aVar.a0 || ((valueAnimator = q5aVar.Z1) != null && valueAnimator.isRunning())) {
            s47Var.setScaleX(0.0f);
            s47Var.setScaleY(0.0f);
        }
        return new rc9(s47Var);
    }
}
