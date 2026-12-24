package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v33 extends ai9 {
    public final w33 c;

    public v33(w33 w33Var) {
        this.c = w33Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        w33 w33Var = this.c;
        if (w33Var.Q1) {
            return w33Var.P1.size() + 3;
        }
        if (w33Var.R1) {
            return 2;
        }
        return 1;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            w33 w33Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) w33Var.P1.get(i - 3);
            long F1 = fc7.F1(peer);
            int i3 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
            int i4 = w33Var.a;
            if (i3 > 0) {
                M0 = pk7.u1(i4).Z1(Long.valueOf(F1));
                str = wi6.M0(2131742822, null);
            } else {
                M0 = pk7.u1(i4).M0(Long.valueOf(-F1));
                str = null;
            }
            xj5 xj5Var = (xj5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            xj5Var.e(M0, null, str, z);
            if (peer != w33Var.U1) {
                z2 = false;
            }
            xj5Var.c(z2, false);
        } else if (i2 == 2) {
            jm5 jm5Var = (jm5) view;
            jm5Var.setTextSize(15.0f);
            jm5Var.setPadding(0, 0, 0, bm.M(2.0f));
            jm5Var.setText(wi6.M0(2131742916, null).replace(":", ""));
        } else if (i2 == 1) {
            ((wxb) view).setText(bm.I2(bm.R2(wi6.M0(2131742903, null), p0c.F6, 0, new pe2(this, (byte) 21), null), true, bm.M(1.0f), bm.M(1.0f)));
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        w33 w33Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = w33Var.S1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624327, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, o6f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    if (z) {
                        a0 = wi6.a0(null, null, 2131744384, new Object[0]);
                    } else {
                        a0 = wi6.a0(null, null, 2131744381, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    r1c.X(textView, p0c.A6, null);
                    u1Var.addView(textView, o6f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    r1c.X(textView2, p0c.d5, null);
                    if (z) {
                        a02 = wi6.a0(null, null, 2131742931, new Object[0]);
                    } else {
                        a02 = wi6.a0(null, null, 2131742806, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, o6f.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new xj5(context, 1, 0, false);
                }
            } else {
                frameLayout = new jm5(context, 22);
            }
        } else {
            wxb wxbVar = new wxb(context);
            r1c.h(p0c.U6, w33Var.H0, wxbVar);
            wxbVar.setTopPadding(17);
            wxbVar.setBottomPadding(17);
            frameLayout = wxbVar;
        }
        frameLayout.setLayoutParams(new oi9(-1, -2));
        return new cj9(frameLayout);
    }
}
