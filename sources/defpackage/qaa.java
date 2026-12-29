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
public final class qaa extends bh9 {
    public final qba c;

    public qaa(qba qbaVar) {
        this.c = qbaVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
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
        qba qbaVar = this.c;
        if (i == qbaVar.a) {
            return 7;
        }
        if (i < qbaVar.b || i >= qbaVar.c) {
            if (i < qbaVar.d || i >= qbaVar.e) {
                if (i >= qbaVar.I && i < qbaVar.J) {
                    return 1;
                }
                if (i < qbaVar.r || i >= qbaVar.s) {
                    if (qbaVar.C0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (qbaVar.D0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == qbaVar.w) {
                        return 6;
                    }
                    if (qbaVar.A0.indexOfKey(i) < 0 && i != qbaVar.f && i != qbaVar.H && i != qbaVar.n && i != qbaVar.h && i != qbaVar.y) {
                        if (i == qbaVar.x) {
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
    public final void t(defpackage.ci9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qaa.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        r87 r87Var;
        int p;
        ValueAnimator valueAnimator;
        qba qbaVar = this.c;
        int i2 = qbaVar.d0;
        ule uleVar = qbaVar.d1;
        boolean z = false;
        if (i == 0) {
            Context context = qbaVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            r87Var = new waa(qbaVar, context, z);
        } else if (i == 2) {
            r87Var = new ImageView(qbaVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = qbaVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (qbaVar.k1) {
                    p = yle.s(qbaVar.j1, yle.q1(0.4f, yle.v0(null, yle.X5, false)));
                } else {
                    p = so2.p(yle.v0(null, yle.Ff, false), 99);
                }
                if (qbaVar.k1) {
                    textView.setBackground(yle.Z(nm.M(11.0f), p));
                } else {
                    ShapeDrawable Z = yle.Z(nm.M(11.0f), p);
                    wme g = ane.g(yle.Ff, 99);
                    textView.setBackground(Z);
                    ane.j(textView, Z, g, null, null);
                }
                textView.setTypeface(nm.o());
                textView.setPadding(nm.M(4.0f), nm.M(1.66f), nm.M(4.0f), nm.M(2.0f));
                frameLayout.addView(textView, euh.e(-2, -2, 17));
                r87Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(qbaVar.getContext());
                ck ckVar = new ck(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = ckVar;
                ckVar.b(0.3f, 250L, i63.h);
                ckVar.setTextSize(nm.M(14.0f));
                ckVar.setTypeface(nm.o());
                ane.U(ckVar, yle.Bi, uleVar);
                ckVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = yle.xi;
                qw9 e = qle.e(yle.u0(i3, uleVar), 8.0f);
                wme M = ane.M(i3);
                wme e2 = ane.e(i3);
                frameLayout3.setBackground(e);
                ane.j(frameLayout3, e, M, e2, uleVar);
                frameLayout3.addView(ckVar, euh.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, euh.c(-1.0f, -1));
                uu8 uu8Var = new uu8(uleVar, frameLayout2.getContext(), false);
                frameLayout2.c = uu8Var;
                uu8Var.setIcon(2131624327);
                frameLayout2.addView(uu8Var, euh.c(-1.0f, -1));
                r87Var = frameLayout2;
            } else if (i == 6) {
                r87 r87Var2 = new r87(qbaVar.getContext(), (byte) 6);
                r87Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    r87Var2.setText(fj6.M0(2131745171, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    r87Var2.setText(fj6.M0(2131745911, null));
                } else {
                    r87Var2.setText(fj6.M0(2131751099, null));
                }
                r87Var2.setGravity(17);
                ane.X(r87Var2, yle.s6, uleVar);
                r87Var = r87Var2;
            } else if (i == 7) {
                View to4Var = new to4(qbaVar.getContext(), 52, (byte) 0);
                to4Var.setTag("searchbox");
                r87Var = to4Var;
            } else {
                r87Var = new aba(qbaVar, qbaVar.getContext());
            }
        } else {
            aba abaVar = new aba(qbaVar, qbaVar.getContext());
            if (i == 8) {
                abaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(abaVar);
                abaVar.f = imageReceiver;
                abaVar.n = imageReceiver;
                imageReceiver.e0(qbaVar.R);
                qbaVar.S = abaVar;
                abaVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            }
            r87Var = abaVar;
        }
        if (qbaVar.a0 || ((valueAnimator = qbaVar.Z1) != null && valueAnimator.isRunning())) {
            r87Var.setScaleX(0.0f);
            r87Var.setScaleY(0.0f);
        }
        return new ci9(r87Var);
    }
}
