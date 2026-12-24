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
public final class iba extends ai9 {
    public final jca c;

    public iba(jca jcaVar) {
        this.c = jcaVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
        jca jcaVar = this.c;
        if (i == jcaVar.a) {
            return 7;
        }
        if (i < jcaVar.b || i >= jcaVar.c) {
            if (i < jcaVar.d || i >= jcaVar.e) {
                if (i >= jcaVar.F && i < jcaVar.G) {
                    return 1;
                }
                if (i < jcaVar.r || i >= jcaVar.s) {
                    if (jcaVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (jcaVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == jcaVar.w) {
                        return 6;
                    }
                    if (jcaVar.x0.indexOfKey(i) < 0 && i != jcaVar.f && i != jcaVar.E && i != jcaVar.n && i != jcaVar.h && i != jcaVar.y) {
                        if (i == jcaVar.x) {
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
    public final void t(defpackage.cj9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iba.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        cc9 cc9Var;
        int p;
        ValueAnimator valueAnimator;
        jca jcaVar = this.c;
        int i2 = jcaVar.a0;
        k0c k0cVar = jcaVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = jcaVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            cc9Var = new oba(jcaVar, context, z);
        } else if (i == 2) {
            cc9Var = new ImageView(jcaVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = jcaVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (jcaVar.h1) {
                    p = p0c.s(jcaVar.g1, p0c.p1(0.4f, p0c.v0(null, p0c.X5, false)));
                } else {
                    p = fp2.p(p0c.v0(null, p0c.Ff, false), 99);
                }
                if (jcaVar.h1) {
                    textView.setBackground(p0c.Z(bm.M(11.0f), p));
                } else {
                    ShapeDrawable Z = p0c.Z(bm.M(11.0f), p);
                    n1c g = r1c.g(p0c.Ff, 99);
                    textView.setBackground(Z);
                    r1c.j(textView, Z, g, null, null);
                }
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
                frameLayout.addView(textView, n6f.e(-2, -2, 17));
                cc9Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(jcaVar.getContext());
                mj mjVar = new mj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = mjVar;
                mjVar.b(0.3f, 250L, a73.h);
                mjVar.setTextSize(bm.M(14.0f));
                mjVar.setTypeface(bm.o());
                r1c.U(mjVar, p0c.Bi, k0cVar);
                mjVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = p0c.xi;
                tx9 e = g0c.e(p0c.u0(i3, k0cVar), 8.0f);
                n1c M = r1c.M(i3);
                n1c e2 = r1c.e(i3);
                frameLayout3.setBackground(e);
                r1c.j(frameLayout3, e, M, e2, k0cVar);
                frameLayout3.addView(mjVar, n6f.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, n6f.c(-1.0f, -1));
                cv8 cv8Var = new cv8(k0cVar, frameLayout2.getContext(), false);
                frameLayout2.c = cv8Var;
                cv8Var.setIcon(2131624314);
                frameLayout2.addView(cv8Var, n6f.c(-1.0f, -1));
                cc9Var = frameLayout2;
            } else if (i == 6) {
                cc9 cc9Var2 = new cc9(jcaVar.getContext(), (byte) 1);
                cc9Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    cc9Var2.setText(wi6.M0(2131745232, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    cc9Var2.setText(wi6.M0(2131745972, null));
                } else {
                    cc9Var2.setText(wi6.M0(2131751132, null));
                }
                cc9Var2.setGravity(17);
                r1c.X(cc9Var2, p0c.s6, k0cVar);
                cc9Var = cc9Var2;
            } else if (i == 7) {
                View vn4Var = new vn4(jcaVar.getContext(), 52, (byte) 0);
                vn4Var.setTag("searchbox");
                cc9Var = vn4Var;
            } else {
                cc9Var = new sba(jcaVar, jcaVar.getContext());
            }
        } else {
            sba sbaVar = new sba(jcaVar, jcaVar.getContext());
            if (i == 8) {
                sbaVar.P = true;
                ImageReceiver imageReceiver = new ImageReceiver(sbaVar);
                sbaVar.f = imageReceiver;
                sbaVar.n = imageReceiver;
                imageReceiver.e0(jcaVar.O);
                jcaVar.P = sbaVar;
                sbaVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            cc9Var = sbaVar;
        }
        if (jcaVar.U || ((valueAnimator = jcaVar.W1) != null && valueAnimator.isRunning())) {
            cc9Var.setScaleX(0.0f);
            cc9Var.setScaleY(0.0f);
        }
        return new cj9(cc9Var);
    }
}
