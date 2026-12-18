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
public final class hha extends an9 {
    public final iia c;

    public hha(iia iiaVar) {
        this.c = iiaVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        iia iiaVar = this.c;
        if (i == iiaVar.a) {
            return 7;
        }
        if (i < iiaVar.b || i >= iiaVar.c) {
            if (i < iiaVar.d || i >= iiaVar.e) {
                if (i >= iiaVar.I && i < iiaVar.J) {
                    return 1;
                }
                if (i < iiaVar.r || i >= iiaVar.s) {
                    if (iiaVar.C0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (iiaVar.D0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == iiaVar.w) {
                        return 6;
                    }
                    if (iiaVar.A0.indexOfKey(i) < 0 && i != iiaVar.f && i != iiaVar.H && i != iiaVar.n && i != iiaVar.h && i != iiaVar.y) {
                        if (i == iiaVar.x) {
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
    public final void t(defpackage.co9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hha.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ch9 ch9Var;
        int o;
        ValueAnimator valueAnimator;
        iia iiaVar = this.c;
        int i2 = iiaVar.d0;
        f6c f6cVar = iiaVar.d1;
        boolean z = false;
        if (i == 0) {
            Context context = iiaVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            ch9Var = new nha(iiaVar, context, z);
        } else if (i == 2) {
            ch9Var = new ImageView(iiaVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = iiaVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (iiaVar.k1) {
                    o = j6c.s(iiaVar.j1, j6c.p1(0.4f, j6c.v0(null, j6c.X5, false)));
                } else {
                    o = lq2.o(j6c.v0(null, j6c.Ff, false), 99);
                }
                if (iiaVar.k1) {
                    textView.setBackground(j6c.Y(cm.M(11.0f), o));
                } else {
                    ShapeDrawable Y = j6c.Y(cm.M(11.0f), o);
                    i7c g = m7c.g(j6c.Ff, 99);
                    textView.setBackground(Y);
                    m7c.j(textView, Y, g, null, null);
                }
                textView.setTypeface(cm.o());
                textView.setPadding(cm.M(4.0f), cm.M(1.66f), cm.M(4.0f), cm.M(2.0f));
                frameLayout.addView(textView, zdf.e(-2, -2, 17));
                ch9Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(iiaVar.getContext());
                nj njVar = new nj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = njVar;
                njVar.b(0.3f, 250L, i83.h);
                njVar.setTextSize(cm.M(14.0f));
                njVar.setTypeface(cm.o());
                m7c.U(njVar, j6c.Bi, f6cVar);
                njVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = j6c.xi;
                w2a e = b6c.e(j6c.u0(i3, f6cVar), 8.0f);
                i7c M = m7c.M(i3);
                i7c e2 = m7c.e(i3);
                frameLayout3.setBackground(e);
                m7c.j(frameLayout3, e, M, e2, f6cVar);
                frameLayout3.addView(njVar, zdf.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, zdf.c(-1.0f, -1));
                d09 d09Var = new d09(f6cVar, frameLayout2.getContext(), false);
                frameLayout2.c = d09Var;
                d09Var.setIcon(2131624326);
                frameLayout2.addView(d09Var, zdf.c(-1.0f, -1));
                ch9Var = frameLayout2;
            } else if (i == 6) {
                ch9 ch9Var2 = new ch9(iiaVar.getContext(), (byte) 1);
                ch9Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    ch9Var2.setText(on6.M0(2131745246, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    ch9Var2.setText(on6.M0(2131745986, null));
                } else {
                    ch9Var2.setText(on6.M0(2131751135, null));
                }
                ch9Var2.setGravity(17);
                m7c.X(ch9Var2, j6c.s6, f6cVar);
                ch9Var = ch9Var2;
            } else if (i == 7) {
                View qr4Var = new qr4(iiaVar.getContext(), 52, (byte) 0);
                qr4Var.setTag("searchbox");
                ch9Var = qr4Var;
            } else {
                ch9Var = new rha(iiaVar, iiaVar.getContext());
            }
        } else {
            rha rhaVar = new rha(iiaVar, iiaVar.getContext());
            if (i == 8) {
                rhaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(rhaVar);
                rhaVar.f = imageReceiver;
                rhaVar.n = imageReceiver;
                imageReceiver.f0(iiaVar.R);
                iiaVar.S = rhaVar;
                rhaVar.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
            }
            ch9Var = rhaVar;
        }
        if (iiaVar.a0 || ((valueAnimator = iiaVar.Z1) != null && valueAnimator.isRunning())) {
            ch9Var.setScaleX(0.0f);
            ch9Var.setScaleY(0.0f);
        }
        return new co9(ch9Var);
    }
}
