package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class d8a extends xe9 {
    public final e9a c;

    public d8a(e9a e9aVar) {
        this.c = e9aVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        e9a e9aVar = this.c;
        if (i == e9aVar.a) {
            return 7;
        }
        if (i < e9aVar.b || i >= e9aVar.c) {
            if (i < e9aVar.d || i >= e9aVar.e) {
                if (i >= e9aVar.F && i < e9aVar.G) {
                    return 1;
                }
                if (i < e9aVar.r || i >= e9aVar.s) {
                    if (e9aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (e9aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == e9aVar.w) {
                        return 6;
                    }
                    if (e9aVar.x0.indexOfKey(i) < 0 && i != e9aVar.f && i != e9aVar.E && i != e9aVar.n && i != e9aVar.h && i != e9aVar.y) {
                        if (i == e9aVar.x) {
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
    public final void t(defpackage.zf9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d8a.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        a99 a99Var;
        int o;
        e9a e9aVar = this.c;
        int i2 = e9aVar.a0;
        ewb ewbVar = e9aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = e9aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            a99Var = new j8a(e9aVar, context, z);
        } else if (i == 2) {
            a99Var = new ImageView(e9aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = e9aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (e9aVar.h1) {
                    o = jwb.v(e9aVar.g1, jwb.r1(0.4f, jwb.x0(null, jwb.d6, false)));
                } else {
                    o = vo2.o(jwb.x0(null, jwb.Lf, false), 99);
                }
                if (e9aVar.h1) {
                    textView.setBackground(jwb.b0(am.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = jwb.b0(am.M(11.0f), o);
                    dxb g = hxb.g(jwb.Lf, 99);
                    textView.setBackground(b0);
                    hxb.j(textView, b0, g, null, null);
                }
                textView.setTypeface(am.o());
                textView.setPadding(am.M(4.0f), am.M(1.66f), am.M(4.0f), am.M(2.0f));
                frameLayout.addView(textView, b1f.e(-2, -2, 17));
                a99Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(e9aVar.getContext());
                lj ljVar = new lj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = ljVar;
                ljVar.b(0.3f, 250L, r63.h);
                ljVar.setTextSize(am.M(14.0f));
                ljVar.setTypeface(am.o());
                hxb.U(ljVar, jwb.Hi, ewbVar);
                ljVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = jwb.Di;
                pg0 e = awb.e(jwb.w0(i3, ewbVar), 8.0f);
                dxb M = hxb.M(i3);
                dxb e2 = hxb.e(i3);
                frameLayout3.setBackground(e);
                hxb.j(frameLayout3, e, M, e2, ewbVar);
                frameLayout3.addView(ljVar, b1f.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, b1f.c(-1.0f, -1));
                fs8 fs8Var = new fs8(ewbVar, frameLayout2.getContext(), false);
                frameLayout2.c = fs8Var;
                fs8Var.setIcon(2131624313);
                frameLayout2.addView(fs8Var, b1f.c(-1.0f, -1));
                a99Var = frameLayout2;
            } else if (i == 6) {
                a99 a99Var2 = new a99(e9aVar.getContext(), (byte) 1);
                a99Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    a99Var2.setText(jh6.M0(2131745298, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    a99Var2.setText(jh6.M0(2131746038, null));
                } else {
                    a99Var2.setText(jh6.M0(2131751135, null));
                }
                a99Var2.setGravity(17);
                hxb.X(a99Var2, jwb.y6, ewbVar);
                a99Var = a99Var2;
            } else if (i == 7) {
                View hn4Var = new hn4(e9aVar.getContext(), 52, (byte) 0);
                hn4Var.setTag("searchbox");
                a99Var = hn4Var;
            } else {
                a99Var = new n8a(e9aVar, e9aVar.getContext());
            }
        } else {
            n8a n8aVar = new n8a(e9aVar, e9aVar.getContext());
            if (i == 8) {
                n8aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(n8aVar);
                n8aVar.h = imageReceiver;
                n8aVar.r = imageReceiver;
                imageReceiver.g0(e9aVar.O);
                e9aVar.P = n8aVar;
                n8aVar.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
            }
            a99Var = n8aVar;
        }
        if (e9aVar.g()) {
            a99Var.setScaleX(0.0f);
            a99Var.setScaleY(0.0f);
        }
        return new zf9(a99Var);
    }
}
