package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class k8a extends gf9 {
    public final m9a c;

    public k8a(m9a m9aVar) {
        this.c = m9aVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        m9a m9aVar = this.c;
        if (i == m9aVar.a) {
            return 7;
        }
        if (i < m9aVar.b || i >= m9aVar.c) {
            if (i < m9aVar.d || i >= m9aVar.e) {
                if (i >= m9aVar.F && i < m9aVar.G) {
                    return 1;
                }
                if (i < m9aVar.r || i >= m9aVar.s) {
                    if (m9aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (m9aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == m9aVar.w) {
                        return 6;
                    }
                    if (m9aVar.x0.indexOfKey(i) < 0 && i != m9aVar.f && i != m9aVar.E && i != m9aVar.n && i != m9aVar.h && i != m9aVar.y) {
                        if (i == m9aVar.x) {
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
    public final void t(defpackage.ig9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k8a.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        j99 j99Var;
        int o;
        m9a m9aVar = this.c;
        int i2 = m9aVar.a0;
        iwb iwbVar = m9aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = m9aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            j99Var = new q8a(m9aVar, context, z);
        } else if (i == 2) {
            j99Var = new ImageView(m9aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = m9aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (m9aVar.h1) {
                    o = nwb.v(m9aVar.g1, nwb.r1(0.4f, nwb.x0(null, nwb.d6, false)));
                } else {
                    o = vo2.o(nwb.x0(null, nwb.Lf, false), 99);
                }
                if (m9aVar.h1) {
                    textView.setBackground(nwb.b0(bm.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = nwb.b0(bm.M(11.0f), o);
                    hxb g = lxb.g(nwb.Lf, 99);
                    textView.setBackground(b0);
                    lxb.j(textView, b0, g, null, null);
                }
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
                frameLayout.addView(textView, k1f.e(-2, -2, 17));
                j99Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(m9aVar.getContext());
                mj mjVar = new mj(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = mjVar;
                mjVar.b(0.3f, 250L, t63.h);
                mjVar.setTextSize(bm.M(14.0f));
                mjVar.setTypeface(bm.o());
                lxb.U(mjVar, nwb.Hi, iwbVar);
                mjVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = nwb.Di;
                pg0 e = ewb.e(nwb.w0(i3, iwbVar), 8.0f);
                hxb M = lxb.M(i3);
                hxb e2 = lxb.e(i3);
                frameLayout3.setBackground(e);
                lxb.j(frameLayout3, e, M, e2, iwbVar);
                frameLayout3.addView(mjVar, k1f.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, k1f.c(-1.0f, -1));
                ps8 ps8Var = new ps8(iwbVar, frameLayout2.getContext(), false);
                frameLayout2.c = ps8Var;
                ps8Var.setIcon(2131624313);
                frameLayout2.addView(ps8Var, k1f.c(-1.0f, -1));
                j99Var = frameLayout2;
            } else if (i == 6) {
                j99 j99Var2 = new j99(m9aVar.getContext(), (byte) 1);
                j99Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    j99Var2.setText(kh6.M0(2131745312, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    j99Var2.setText(kh6.M0(2131746046, null));
                } else {
                    j99Var2.setText(kh6.M0(2131751134, null));
                }
                j99Var2.setGravity(17);
                lxb.X(j99Var2, nwb.y6, iwbVar);
                j99Var = j99Var2;
            } else if (i == 7) {
                View in4Var = new in4(m9aVar.getContext(), 52, (byte) 0);
                in4Var.setTag("searchbox");
                j99Var = in4Var;
            } else {
                j99Var = new u8a(m9aVar, m9aVar.getContext());
            }
        } else {
            u8a u8aVar = new u8a(m9aVar, m9aVar.getContext());
            if (i == 8) {
                u8aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(u8aVar);
                u8aVar.h = imageReceiver;
                u8aVar.r = imageReceiver;
                imageReceiver.g0(m9aVar.O);
                m9aVar.P = u8aVar;
                u8aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            j99Var = u8aVar;
        }
        if (m9aVar.g()) {
            j99Var.setScaleX(0.0f);
            j99Var.setScaleY(0.0f);
        }
        return new ig9(j99Var);
    }
}
