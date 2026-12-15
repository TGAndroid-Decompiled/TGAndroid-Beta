package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class h9a extends zf9 {
    public final jaa c;

    public h9a(jaa jaaVar) {
        this.c = jaaVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
        jaa jaaVar = this.c;
        if (i == jaaVar.a) {
            return 7;
        }
        if (i < jaaVar.b || i >= jaaVar.c) {
            if (i < jaaVar.d || i >= jaaVar.e) {
                if (i >= jaaVar.F && i < jaaVar.G) {
                    return 1;
                }
                if (i < jaaVar.r || i >= jaaVar.s) {
                    if (jaaVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (jaaVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == jaaVar.w) {
                        return 6;
                    }
                    if (jaaVar.x0.indexOfKey(i) < 0 && i != jaaVar.f && i != jaaVar.E && i != jaaVar.n && i != jaaVar.h && i != jaaVar.y) {
                        if (i == jaaVar.x) {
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
    public final void t(defpackage.bh9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h9a.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        ba9 ba9Var;
        int o;
        jaa jaaVar = this.c;
        int i2 = jaaVar.a0;
        rxb rxbVar = jaaVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = jaaVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            ba9Var = new n9a(jaaVar, context, z);
        } else if (i == 2) {
            ba9Var = new ImageView(jaaVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = jaaVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (jaaVar.h1) {
                    o = vxb.s(jaaVar.g1, vxb.p1(0.4f, vxb.v0(null, vxb.X5, false)));
                } else {
                    o = hp2.o(vxb.v0(null, vxb.Ff, false), 99);
                }
                if (jaaVar.h1) {
                    textView.setBackground(vxb.Y(bm.M(11.0f), o));
                } else {
                    ShapeDrawable Y = vxb.Y(bm.M(11.0f), o);
                    tyb g = xyb.g(vxb.Ff, 99);
                    textView.setBackground(Y);
                    xyb.j(textView, Y, g, null, null);
                }
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
                frameLayout.addView(textView, x2f.e(-2, -2, 17));
                ba9Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(jaaVar.getContext());
                mj mjVar = new mj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = mjVar;
                mjVar.b(0.3f, 250L, f73.h);
                mjVar.setTextSize(bm.M(14.0f));
                mjVar.setTypeface(bm.o());
                xyb.U(mjVar, vxb.Bi, rxbVar);
                mjVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = vxb.xi;
                tv9 e = nxb.e(vxb.u0(i3, rxbVar), 8.0f);
                tyb M = xyb.M(i3);
                tyb e2 = xyb.e(i3);
                frameLayout3.setBackground(e);
                xyb.j(frameLayout3, e, M, e2, rxbVar);
                frameLayout3.addView(mjVar, x2f.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, x2f.c(-1.0f, -1));
                ft8 ft8Var = new ft8(rxbVar, frameLayout2.getContext(), false);
                frameLayout2.c = ft8Var;
                ft8Var.setIcon(2131624313);
                frameLayout2.addView(ft8Var, x2f.c(-1.0f, -1));
                ba9Var = frameLayout2;
            } else if (i == 6) {
                ba9 ba9Var2 = new ba9(jaaVar.getContext(), (byte) 1);
                ba9Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    ba9Var2.setText(fi6.M0(2131745282, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    ba9Var2.setText(fi6.M0(2131746022, null));
                } else {
                    ba9Var2.setText(fi6.M0(2131751135, null));
                }
                ba9Var2.setGravity(17);
                xyb.X(ba9Var2, vxb.s6, rxbVar);
                ba9Var = ba9Var2;
            } else if (i == 7) {
                View vn4Var = new vn4(jaaVar.getContext(), 52, (byte) 0);
                vn4Var.setTag("searchbox");
                ba9Var = vn4Var;
            } else {
                ba9Var = new r9a(jaaVar, jaaVar.getContext());
            }
        } else {
            r9a r9aVar = new r9a(jaaVar, jaaVar.getContext());
            if (i == 8) {
                r9aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(r9aVar);
                r9aVar.h = imageReceiver;
                r9aVar.r = imageReceiver;
                imageReceiver.g0(jaaVar.O);
                jaaVar.P = r9aVar;
                r9aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            ba9Var = r9aVar;
        }
        if (jaaVar.g()) {
            ba9Var.setScaleX(0.0f);
            ba9Var.setScaleY(0.0f);
        }
        return new bh9(ba9Var);
    }
}
