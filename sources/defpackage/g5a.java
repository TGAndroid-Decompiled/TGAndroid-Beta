package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class g5a extends sb9 {
    public final h6a c;

    public g5a(h6a h6aVar) {
        this.c = h6aVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
        h6a h6aVar = this.c;
        if (i == h6aVar.a) {
            return 7;
        }
        if (i < h6aVar.b || i >= h6aVar.c) {
            if (i < h6aVar.d || i >= h6aVar.e) {
                if (i >= h6aVar.F && i < h6aVar.G) {
                    return 1;
                }
                if (i < h6aVar.r || i >= h6aVar.s) {
                    if (h6aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (h6aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == h6aVar.w) {
                        return 6;
                    }
                    if (h6aVar.x0.indexOfKey(i) < 0 && i != h6aVar.f && i != h6aVar.E && i != h6aVar.n && i != h6aVar.h && i != h6aVar.y) {
                        if (i == h6aVar.x) {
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
    public final void t(defpackage.yc9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g5a.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        s59 s59Var;
        int o;
        h6a h6aVar = this.c;
        int i2 = h6aVar.a0;
        ysb ysbVar = h6aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = h6aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            s59Var = new m5a(h6aVar, context, z);
        } else if (i == 2) {
            s59Var = new ImageView(h6aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = h6aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (h6aVar.h1) {
                    o = ctb.v(h6aVar.g1, ctb.p1(0.4f, ctb.w0(null, ctb.d6, false)));
                } else {
                    o = yn2.o(ctb.w0(null, ctb.Lf, false), 99);
                }
                if (h6aVar.h1) {
                    textView.setBackground(ctb.b0(gl.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = ctb.b0(gl.M(11.0f), o);
                    wtb g = aub.g(ctb.Lf, 99);
                    textView.setBackground(b0);
                    aub.j(textView, b0, g, null, null);
                }
                textView.setTypeface(gl.o());
                textView.setPadding(gl.M(4.0f), gl.M(1.66f), gl.M(4.0f), gl.M(2.0f));
                frameLayout.addView(textView, uxe.e(-2, -2, 17));
                s59Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(h6aVar.getContext());
                ri riVar = new ri(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = riVar;
                riVar.b(0.3f, 250L, q53.h);
                riVar.setTextSize(gl.M(14.0f));
                riVar.setTypeface(gl.o());
                aub.U(riVar, ctb.Ji, ysbVar);
                riVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = ctb.Fi;
                rf0 e = usb.e(ctb.v0(i3, ysbVar), 8.0f);
                wtb M = aub.M(i3);
                wtb e2 = aub.e(i3);
                frameLayout3.setBackground(e);
                aub.j(frameLayout3, e, M, e2, ysbVar);
                frameLayout3.addView(riVar, uxe.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, uxe.c(-1.0f, -1));
                ep8 ep8Var = new ep8(ysbVar, frameLayout2.getContext(), false);
                frameLayout2.c = ep8Var;
                ep8Var.setIcon(2131624312);
                frameLayout2.addView(ep8Var, uxe.c(-1.0f, -1));
                s59Var = frameLayout2;
            } else if (i == 6) {
                s59 s59Var2 = new s59(h6aVar.getContext(), (byte) 1);
                s59Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    s59Var2.setText(ve6.M0(2131745368, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    s59Var2.setText(ve6.M0(2131746099, null));
                } else {
                    s59Var2.setText(ve6.M0(2131751133, null));
                }
                s59Var2.setGravity(17);
                aub.X(s59Var2, ctb.y6, ysbVar);
                s59Var = s59Var2;
            } else if (i == 7) {
                View zl4Var = new zl4(h6aVar.getContext(), 52, (byte) 0);
                zl4Var.setTag("searchbox");
                s59Var = zl4Var;
            } else {
                s59Var = new q5a(h6aVar, h6aVar.getContext());
            }
        } else {
            q5a q5aVar = new q5a(h6aVar, h6aVar.getContext());
            if (i == 8) {
                q5aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(q5aVar);
                q5aVar.h = imageReceiver;
                q5aVar.r = imageReceiver;
                imageReceiver.g0(h6aVar.O);
                h6aVar.P = q5aVar;
                q5aVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            }
            s59Var = q5aVar;
        }
        if (h6aVar.g()) {
            s59Var.setScaleX(0.0f);
            s59Var.setScaleY(0.0f);
        }
        return new yc9(s59Var);
    }
}
