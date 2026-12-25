package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e63 extends tn9 {
    public final f63 c;

    public e63(f63 f63Var) {
        this.c = f63Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        f63 f63Var = this.c;
        if (f63Var.T1) {
            return f63Var.S1.size() + 3;
        }
        if (f63Var.U1) {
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
    public final void t(vo9 vo9Var, int i) {
        TLObject O0;
        String str;
        boolean z;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            f63 f63Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) f63Var.S1.get(i - 3);
            long F1 = qh7.F1(peer);
            int i3 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
            int i4 = f63Var.a;
            if (i3 > 0) {
                O0 = cq7.w1(i4).b2(Long.valueOf(F1));
                str = uo6.M0(2131742794, null);
            } else {
                O0 = cq7.w1(i4).O0(Long.valueOf(-F1));
                str = null;
            }
            ip5 ip5Var = (ip5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ip5Var.e(O0, null, str, z);
            if (peer != f63Var.X1) {
                z2 = false;
            }
            ip5Var.c(z2, false);
        } else if (i2 == 2) {
            tr5 tr5Var = (tr5) view;
            tr5Var.setTextSize(15.0f);
            tr5Var.setPadding(0, 0, 0, cn.M(2.0f));
            tr5Var.setText(uo6.M0(2131742888, null).replace(":", ""));
        } else if (i2 == 1) {
            ((m4c) view).setText(cn.I2(cn.R2(uo6.M0(2131742875, null), d7c.F6, 0, new dd2(this, (byte) 23), null), true, cn.M(1.0f), cn.M(1.0f)));
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        f63 f63Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = f63Var.V1;
                    ?? t1Var = new t1((byte) 5, context, false);
                    t1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624340, 112, 112, null);
                    imageView.d();
                    t1Var.addView(imageView, eff.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(cn.o());
                    if (z) {
                        a0 = uo6.a0(null, null, 2131744356, new Object[0]);
                    } else {
                        a0 = uo6.a0(null, null, 2131744353, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    f8c.X(textView, d7c.A6, null);
                    t1Var.addView(textView, eff.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    f8c.X(textView2, d7c.d5, null);
                    if (z) {
                        a02 = uo6.a0(null, null, 2131742903, new Object[0]);
                    } else {
                        a02 = uo6.a0(null, null, 2131742778, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var.addView(textView2, eff.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = t1Var;
                } else {
                    frameLayout = new ip5(context, 1, 0, false);
                }
            } else {
                frameLayout = new tr5(context, 22);
            }
        } else {
            m4c m4cVar = new m4c(context);
            f8c.h(d7c.U6, f63Var.K0, m4cVar);
            m4cVar.setTopPadding(17);
            m4cVar.setBottomPadding(17);
            frameLayout = m4cVar;
        }
        frameLayout.setLayoutParams(new ho9(-1, -2));
        return new vo9(frameLayout);
    }
}
