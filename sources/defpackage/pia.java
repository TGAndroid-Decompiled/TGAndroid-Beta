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
public final class pia extends no9 {
    public final pja c;

    public pia(pja pjaVar) {
        this.c = pjaVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
        pja pjaVar = this.c;
        if (i == pjaVar.a) {
            return 7;
        }
        if (i < pjaVar.b || i >= pjaVar.c) {
            if (i < pjaVar.d || i >= pjaVar.e) {
                if (i >= pjaVar.I && i < pjaVar.J) {
                    return 1;
                }
                if (i < pjaVar.r || i >= pjaVar.s) {
                    if (pjaVar.C0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (pjaVar.D0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == pjaVar.w) {
                        return 6;
                    }
                    if (pjaVar.A0.indexOfKey(i) < 0 && i != pjaVar.f && i != pjaVar.H && i != pjaVar.n && i != pjaVar.h && i != pjaVar.y) {
                        if (i == pjaVar.x) {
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
    public final void t(defpackage.pp9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        qi9 qi9Var;
        int p;
        ValueAnimator valueAnimator;
        pja pjaVar = this.c;
        int i2 = pjaVar.d0;
        krd krdVar = pjaVar.d1;
        boolean z = false;
        if (i == 0) {
            Context context = pjaVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            qi9Var = new via(pjaVar, context, z);
        } else if (i == 2) {
            qi9Var = new ImageView(pjaVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = pjaVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (pjaVar.k1) {
                    p = ord.s(pjaVar.j1, ord.q1(0.4f, ord.v0(null, ord.X5, false)));
                } else {
                    p = gr2.p(ord.v0(null, ord.Ff, false), 99);
                }
                if (pjaVar.k1) {
                    textView.setBackground(ord.Z(an.M(11.0f), p));
                } else {
                    ShapeDrawable Z = ord.Z(an.M(11.0f), p);
                    msd g = qsd.g(ord.Ff, 99);
                    textView.setBackground(Z);
                    qsd.j(textView, Z, g, null, null);
                }
                textView.setTypeface(an.o());
                textView.setPadding(an.M(4.0f), an.M(1.66f), an.M(4.0f), an.M(2.0f));
                frameLayout.addView(textView, tzg.e(-2, -2, 17));
                qi9Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(pjaVar.getContext());
                mk mkVar = new mk(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = mkVar;
                mkVar.b(0.3f, 250L, d93.h);
                mkVar.setTextSize(an.M(14.0f));
                mkVar.setTypeface(an.o());
                qsd.U(mkVar, ord.Bi, krdVar);
                mkVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = ord.xi;
                e4a e = grd.e(ord.u0(i3, krdVar), 8.0f);
                msd M = qsd.M(i3);
                msd e2 = qsd.e(i3);
                frameLayout3.setBackground(e);
                qsd.j(frameLayout3, e, M, e2, krdVar);
                frameLayout3.addView(mkVar, tzg.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, tzg.c(-1.0f, -1));
                n19 n19Var = new n19(krdVar, frameLayout2.getContext(), false);
                frameLayout2.c = n19Var;
                n19Var.setIcon(2131624327);
                frameLayout2.addView(n19Var, tzg.c(-1.0f, -1));
                qi9Var = frameLayout2;
            } else if (i == 6) {
                qi9 qi9Var2 = new qi9(pjaVar.getContext(), (byte) 1);
                qi9Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    qi9Var2.setText(qo6.M0(2131745204, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    qi9Var2.setText(qo6.M0(2131745944, null));
                } else {
                    qi9Var2.setText(qo6.M0(2131751099, null));
                }
                qi9Var2.setGravity(17);
                qsd.X(qi9Var2, ord.s6, krdVar);
                qi9Var = qi9Var2;
            } else if (i == 7) {
                View os4Var = new os4(pjaVar.getContext(), 52, (byte) 0);
                os4Var.setTag("searchbox");
                qi9Var = os4Var;
            } else {
                qi9Var = new zia(pjaVar, pjaVar.getContext());
            }
        } else {
            zia ziaVar = new zia(pjaVar, pjaVar.getContext());
            if (i == 8) {
                ziaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(ziaVar);
                ziaVar.f = imageReceiver;
                ziaVar.n = imageReceiver;
                imageReceiver.f0(pjaVar.R);
                pjaVar.S = ziaVar;
                ziaVar.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            }
            qi9Var = ziaVar;
        }
        if (pjaVar.a0 || ((valueAnimator = pjaVar.Z1) != null && valueAnimator.isRunning())) {
            qi9Var.setScaleX(0.0f);
            qi9Var.setScaleY(0.0f);
        }
        return new pp9(qi9Var);
    }
}
