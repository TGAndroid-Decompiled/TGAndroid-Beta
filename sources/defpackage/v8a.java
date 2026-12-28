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
public final class v8a extends jf9 {
    public final v9a c;

    public v8a(v9a v9aVar) {
        this.c = v9aVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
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
        v9a v9aVar = this.c;
        if (i == v9aVar.a) {
            return 7;
        }
        if (i < v9aVar.b || i >= v9aVar.c) {
            if (i < v9aVar.d || i >= v9aVar.e) {
                if (i >= v9aVar.I && i < v9aVar.J) {
                    return 1;
                }
                if (i < v9aVar.r || i >= v9aVar.s) {
                    if (v9aVar.C0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (v9aVar.D0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == v9aVar.w) {
                        return 6;
                    }
                    if (v9aVar.A0.indexOfKey(i) < 0 && i != v9aVar.f && i != v9aVar.H && i != v9aVar.n && i != v9aVar.h && i != v9aVar.y) {
                        if (i == v9aVar.x) {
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
    public final void t(defpackage.kg9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v8a.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        l77 l77Var;
        int p;
        ValueAnimator valueAnimator;
        v9a v9aVar = this.c;
        int i2 = v9aVar.d0;
        wie wieVar = v9aVar.d1;
        boolean z = false;
        if (i == 0) {
            Context context = v9aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            l77Var = new b9a(v9aVar, context, z);
        } else if (i == 2) {
            l77Var = new ImageView(v9aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = v9aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (v9aVar.k1) {
                    p = aje.s(v9aVar.j1, aje.q1(0.4f, aje.v0(null, aje.X5, false)));
                } else {
                    p = ro2.p(aje.v0(null, aje.Ff, false), 99);
                }
                if (v9aVar.k1) {
                    textView.setBackground(aje.Z(nm.M(11.0f), p));
                } else {
                    ShapeDrawable Z = aje.Z(nm.M(11.0f), p);
                    yje g = cke.g(aje.Ff, 99);
                    textView.setBackground(Z);
                    cke.j(textView, Z, g, null, null);
                }
                textView.setTypeface(nm.o());
                textView.setPadding(nm.M(4.0f), nm.M(1.66f), nm.M(4.0f), nm.M(2.0f));
                frameLayout.addView(textView, nqh.e(-2, -2, 17));
                l77Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(v9aVar.getContext());
                ck ckVar = new ck(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = ckVar;
                ckVar.b(0.3f, 250L, h63.h);
                ckVar.setTextSize(nm.M(14.0f));
                ckVar.setTypeface(nm.o());
                cke.U(ckVar, aje.Bi, wieVar);
                ckVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = aje.xi;
                wu9 e = sie.e(aje.u0(i3, wieVar), 8.0f);
                yje M = cke.M(i3);
                yje e2 = cke.e(i3);
                frameLayout3.setBackground(e);
                cke.j(frameLayout3, e, M, e2, wieVar);
                frameLayout3.addView(ckVar, nqh.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, nqh.c(-1.0f, -1));
                ct8 ct8Var = new ct8(wieVar, frameLayout2.getContext(), false);
                frameLayout2.c = ct8Var;
                ct8Var.setIcon(2131624327);
                frameLayout2.addView(ct8Var, nqh.c(-1.0f, -1));
                l77Var = frameLayout2;
            } else if (i == 6) {
                l77 l77Var2 = new l77(v9aVar.getContext(), (byte) 6);
                l77Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    l77Var2.setText(ki6.M0(2131745204, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    l77Var2.setText(ki6.M0(2131745944, null));
                } else {
                    l77Var2.setText(ki6.M0(2131751099, null));
                }
                l77Var2.setGravity(17);
                cke.X(l77Var2, aje.s6, wieVar);
                l77Var = l77Var2;
            } else if (i == 7) {
                View so4Var = new so4(v9aVar.getContext(), 52, (byte) 0);
                so4Var.setTag("searchbox");
                l77Var = so4Var;
            } else {
                l77Var = new f9a(v9aVar, v9aVar.getContext());
            }
        } else {
            f9a f9aVar = new f9a(v9aVar, v9aVar.getContext());
            if (i == 8) {
                f9aVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(f9aVar);
                f9aVar.f = imageReceiver;
                f9aVar.n = imageReceiver;
                imageReceiver.e0(v9aVar.R);
                v9aVar.S = f9aVar;
                f9aVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            }
            l77Var = f9aVar;
        }
        if (v9aVar.a0 || ((valueAnimator = v9aVar.Z1) != null && valueAnimator.isRunning())) {
            l77Var.setScaleX(0.0f);
            l77Var.setScaleY(0.0f);
        }
        return new kg9(l77Var);
    }
}
