package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class q7a extends be9 {
    public final r8a c;

    public q7a(r8a r8aVar) {
        this.c = r8aVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        r8a r8aVar = this.c;
        if (i == r8aVar.a) {
            return 7;
        }
        if (i < r8aVar.b || i >= r8aVar.c) {
            if (i < r8aVar.d || i >= r8aVar.e) {
                if (i >= r8aVar.F && i < r8aVar.G) {
                    return 1;
                }
                if (i < r8aVar.r || i >= r8aVar.s) {
                    if (r8aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (r8aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == r8aVar.w) {
                        return 6;
                    }
                    if (r8aVar.x0.indexOfKey(i) < 0 && i != r8aVar.f && i != r8aVar.E && i != r8aVar.n && i != r8aVar.h && i != r8aVar.y) {
                        if (i == r8aVar.x) {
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
    public final void t(defpackage.ef9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7a.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        e89 e89Var;
        int o;
        r8a r8aVar = this.c;
        int i2 = r8aVar.a0;
        nvb nvbVar = r8aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = r8aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            e89Var = new w7a(r8aVar, context, z);
        } else if (i == 2) {
            e89Var = new ImageView(r8aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = r8aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (r8aVar.h1) {
                    o = svb.v(r8aVar.g1, svb.r1(0.4f, svb.x0(null, svb.d6, false)));
                } else {
                    o = qo2.o(svb.x0(null, svb.Lf, false), 99);
                }
                if (r8aVar.h1) {
                    textView.setBackground(svb.b0(ul.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = svb.b0(ul.M(11.0f), o);
                    mwb g = qwb.g(svb.Lf, 99);
                    textView.setBackground(b0);
                    qwb.j(textView, b0, g, null, null);
                }
                textView.setTypeface(ul.o());
                textView.setPadding(ul.M(4.0f), ul.M(1.66f), ul.M(4.0f), ul.M(2.0f));
                frameLayout.addView(textView, n0f.e(-2, -2, 17));
                e89Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(r8aVar.getContext());
                gj gjVar = new gj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = gjVar;
                gjVar.b(0.3f, 250L, n63.h);
                gjVar.setTextSize(ul.M(14.0f));
                gjVar.setTypeface(ul.o());
                qwb.U(gjVar, svb.Hi, nvbVar);
                gjVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = svb.Di;
                kg0 e = jvb.e(svb.w0(i3, nvbVar), 8.0f);
                mwb M = qwb.M(i3);
                mwb e2 = qwb.e(i3);
                frameLayout3.setBackground(e);
                qwb.j(frameLayout3, e, M, e2, nvbVar);
                frameLayout3.addView(gjVar, n0f.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, n0f.c(-1.0f, -1));
                kr8 kr8Var = new kr8(nvbVar, frameLayout2.getContext(), false);
                frameLayout2.c = kr8Var;
                kr8Var.setIcon(2131624313);
                frameLayout2.addView(kr8Var, n0f.c(-1.0f, -1));
                e89Var = frameLayout2;
            } else if (i == 6) {
                e89 e89Var2 = new e89(r8aVar.getContext(), (byte) 1);
                e89Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    e89Var2.setText(fg6.M0(2131745321, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    e89Var2.setText(fg6.M0(2131746055, null));
                } else {
                    e89Var2.setText(fg6.M0(2131751134, null));
                }
                e89Var2.setGravity(17);
                qwb.X(e89Var2, svb.y6, nvbVar);
                e89Var = e89Var2;
            } else if (i == 7) {
                View en4Var = new en4(r8aVar.getContext(), 52, (byte) 0);
                en4Var.setTag("searchbox");
                e89Var = en4Var;
            } else {
                e89Var = new a8a(r8aVar, r8aVar.getContext());
            }
        } else {
            a8a a8aVar = new a8a(r8aVar, r8aVar.getContext());
            if (i == 8) {
                a8aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(a8aVar);
                a8aVar.h = imageReceiver;
                a8aVar.r = imageReceiver;
                imageReceiver.g0(r8aVar.O);
                r8aVar.P = a8aVar;
                a8aVar.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
            }
            e89Var = a8aVar;
        }
        if (r8aVar.g()) {
            e89Var.setScaleX(0.0f);
            e89Var.setScaleY(0.0f);
        }
        return new ef9(e89Var);
    }
}
