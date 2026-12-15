package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class l9a extends dg9 {
    public final naa c;

    public l9a(naa naaVar) {
        this.c = naaVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
        naa naaVar = this.c;
        if (i == naaVar.a) {
            return 7;
        }
        if (i < naaVar.b || i >= naaVar.c) {
            if (i < naaVar.d || i >= naaVar.e) {
                if (i >= naaVar.F && i < naaVar.G) {
                    return 1;
                }
                if (i < naaVar.r || i >= naaVar.s) {
                    if (naaVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (naaVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == naaVar.w) {
                        return 6;
                    }
                    if (naaVar.x0.indexOfKey(i) < 0 && i != naaVar.f && i != naaVar.E && i != naaVar.n && i != naaVar.h && i != naaVar.y) {
                        if (i == naaVar.x) {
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
    public final void t(defpackage.fh9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l9a.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        fa9 fa9Var;
        int o;
        naa naaVar = this.c;
        int i2 = naaVar.a0;
        ayb aybVar = naaVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = naaVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            fa9Var = new r9a(naaVar, context, z);
        } else if (i == 2) {
            fa9Var = new ImageView(naaVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = naaVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (naaVar.h1) {
                    o = eyb.s(naaVar.g1, eyb.p1(0.4f, eyb.v0(null, eyb.X5, false)));
                } else {
                    o = hp2.o(eyb.v0(null, eyb.Ff, false), 99);
                }
                if (naaVar.h1) {
                    textView.setBackground(eyb.Y(bm.M(11.0f), o));
                } else {
                    ShapeDrawable Y = eyb.Y(bm.M(11.0f), o);
                    czb g = gzb.g(eyb.Ff, 99);
                    textView.setBackground(Y);
                    gzb.j(textView, Y, g, null, null);
                }
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
                frameLayout.addView(textView, j3f.e(-2, -2, 17));
                fa9Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(naaVar.getContext());
                mj mjVar = new mj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = mjVar;
                mjVar.b(0.3f, 250L, f73.h);
                mjVar.setTextSize(bm.M(14.0f));
                mjVar.setTypeface(bm.o());
                gzb.U(mjVar, eyb.Bi, aybVar);
                mjVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = eyb.xi;
                xv9 e = wxb.e(eyb.u0(i3, aybVar), 8.0f);
                czb M = gzb.M(i3);
                czb e2 = gzb.e(i3);
                frameLayout3.setBackground(e);
                gzb.j(frameLayout3, e, M, e2, aybVar);
                frameLayout3.addView(mjVar, j3f.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, j3f.c(-1.0f, -1));
                jt8 jt8Var = new jt8(aybVar, frameLayout2.getContext(), false);
                frameLayout2.c = jt8Var;
                jt8Var.setIcon(2131624313);
                frameLayout2.addView(jt8Var, j3f.c(-1.0f, -1));
                fa9Var = frameLayout2;
            } else if (i == 6) {
                fa9 fa9Var2 = new fa9(naaVar.getContext(), (byte) 1);
                fa9Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    fa9Var2.setText(ii6.M0(2131745282, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    fa9Var2.setText(ii6.M0(2131746022, null));
                } else {
                    fa9Var2.setText(ii6.M0(2131751135, null));
                }
                fa9Var2.setGravity(17);
                gzb.X(fa9Var2, eyb.s6, aybVar);
                fa9Var = fa9Var2;
            } else if (i == 7) {
                View yn4Var = new yn4(naaVar.getContext(), 52, (byte) 0);
                yn4Var.setTag("searchbox");
                fa9Var = yn4Var;
            } else {
                fa9Var = new v9a(naaVar, naaVar.getContext());
            }
        } else {
            v9a v9aVar = new v9a(naaVar, naaVar.getContext());
            if (i == 8) {
                v9aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(v9aVar);
                v9aVar.h = imageReceiver;
                v9aVar.r = imageReceiver;
                imageReceiver.g0(naaVar.O);
                naaVar.P = v9aVar;
                v9aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            fa9Var = v9aVar;
        }
        if (naaVar.g()) {
            fa9Var.setScaleX(0.0f);
            fa9Var.setScaleY(0.0f);
        }
        return new fh9(fa9Var);
    }
}
