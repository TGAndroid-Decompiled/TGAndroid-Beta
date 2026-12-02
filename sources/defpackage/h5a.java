package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class h5a extends tb9 {
    public final i6a c;

    public h5a(i6a i6aVar) {
        this.c = i6aVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        i6a i6aVar = this.c;
        if (i == i6aVar.a) {
            return 7;
        }
        if (i < i6aVar.b || i >= i6aVar.c) {
            if (i < i6aVar.d || i >= i6aVar.e) {
                if (i >= i6aVar.F && i < i6aVar.G) {
                    return 1;
                }
                if (i < i6aVar.r || i >= i6aVar.s) {
                    if (i6aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (i6aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == i6aVar.w) {
                        return 6;
                    }
                    if (i6aVar.x0.indexOfKey(i) < 0 && i != i6aVar.f && i != i6aVar.E && i != i6aVar.n && i != i6aVar.h && i != i6aVar.y) {
                        if (i == i6aVar.x) {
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
    public final void t(defpackage.zc9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h5a.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        u59 u59Var;
        int o;
        i6a i6aVar = this.c;
        int i2 = i6aVar.a0;
        atb atbVar = i6aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = i6aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            u59Var = new n5a(i6aVar, context, z);
        } else if (i == 2) {
            u59Var = new ImageView(i6aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = i6aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (i6aVar.h1) {
                    o = etb.v(i6aVar.g1, etb.p1(0.4f, etb.w0(null, etb.d6, false)));
                } else {
                    o = yn2.o(etb.w0(null, etb.Lf, false), 99);
                }
                if (i6aVar.h1) {
                    textView.setBackground(etb.b0(gl.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = etb.b0(gl.M(11.0f), o);
                    ytb g = cub.g(etb.Lf, 99);
                    textView.setBackground(b0);
                    cub.j(textView, b0, g, null, null);
                }
                textView.setTypeface(gl.o());
                textView.setPadding(gl.M(4.0f), gl.M(1.66f), gl.M(4.0f), gl.M(2.0f));
                frameLayout.addView(textView, vxe.e(-2, -2, 17));
                u59Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(i6aVar.getContext());
                ri riVar = new ri(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = riVar;
                riVar.b(0.3f, 250L, q53.h);
                riVar.setTextSize(gl.M(14.0f));
                riVar.setTypeface(gl.o());
                cub.U(riVar, etb.Ji, atbVar);
                riVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = etb.Fi;
                rf0 e = wsb.e(etb.v0(i3, atbVar), 8.0f);
                ytb M = cub.M(i3);
                ytb e2 = cub.e(i3);
                frameLayout3.setBackground(e);
                cub.j(frameLayout3, e, M, e2, atbVar);
                frameLayout3.addView(riVar, vxe.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, vxe.c(-1.0f, -1));
                fp8 fp8Var = new fp8(atbVar, frameLayout2.getContext(), false);
                frameLayout2.c = fp8Var;
                fp8Var.setIcon(2131624312);
                frameLayout2.addView(fp8Var, vxe.c(-1.0f, -1));
                u59Var = frameLayout2;
            } else if (i == 6) {
                u59 u59Var2 = new u59(i6aVar.getContext(), (byte) 1);
                u59Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    u59Var2.setText(ue6.M0(2131745363, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    u59Var2.setText(ue6.M0(2131746094, null));
                } else {
                    u59Var2.setText(ue6.M0(2131751133, null));
                }
                u59Var2.setGravity(17);
                cub.X(u59Var2, etb.y6, atbVar);
                u59Var = u59Var2;
            } else if (i == 7) {
                View yl4Var = new yl4(i6aVar.getContext(), 52, (byte) 0);
                yl4Var.setTag("searchbox");
                u59Var = yl4Var;
            } else {
                u59Var = new r5a(i6aVar, i6aVar.getContext());
            }
        } else {
            r5a r5aVar = new r5a(i6aVar, i6aVar.getContext());
            if (i == 8) {
                r5aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(r5aVar);
                r5aVar.h = imageReceiver;
                r5aVar.r = imageReceiver;
                imageReceiver.g0(i6aVar.O);
                i6aVar.P = r5aVar;
                r5aVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            }
            u59Var = r5aVar;
        }
        if (i6aVar.g()) {
            u59Var.setScaleX(0.0f);
            u59Var.setScaleY(0.0f);
        }
        return new zc9(u59Var);
    }
}
