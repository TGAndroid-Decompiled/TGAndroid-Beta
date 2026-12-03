package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e33 extends lc9 {
    public final f33 c;

    public e33(f33 f33Var) {
        this.c = f33Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        f33 f33Var = this.c;
        if (f33Var.Q1) {
            return f33Var.P1.size() + 3;
        }
        if (f33Var.R1) {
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
    public final void t(pd9 pd9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            f33 f33Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) f33Var.P1.get(i - 3);
            long C1 = u87.C1(peer);
            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
            int i4 = f33Var.a;
            if (i3 > 0) {
                M0 = ah7.s1(i4).X1(Long.valueOf(C1));
                str = qf6.M0(2131742985, null);
            } else {
                M0 = ah7.s1(i4).M0(Long.valueOf(-C1));
                str = null;
            }
            wg5 wg5Var = (wg5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            wg5Var.e(M0, null, str, z);
            if (peer != f33Var.U1) {
                z2 = false;
            }
            wg5Var.c(z2, false);
        } else if (i2 == 2) {
            hj5 hj5Var = (hj5) view;
            hj5Var.setTextSize(15.0f);
            hj5Var.setPadding(0, 0, 0, pl.M(2.0f));
            hj5Var.setText(qf6.M0(2131743079, null).replace(":", ""));
        } else if (i2 == 1) {
            ((grb) view).setText(pl.G2(pl.P2(qf6.M0(2131743066, null), wtb.L6, 0, new ce2(this, (byte) 21), null), true, pl.M(1.0f), pl.M(1.0f)));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        f33 f33Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = f33Var.S1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624325, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, sye.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(pl.o());
                    if (z) {
                        a0 = qf6.a0(null, null, 2131744544, new Object[0]);
                    } else {
                        a0 = qf6.a0(null, null, 2131744541, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    uub.X(textView, wtb.G6, null);
                    u1Var.addView(textView, sye.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    uub.X(textView2, wtb.j5, null);
                    if (z) {
                        a02 = qf6.a0(null, null, 2131743094, new Object[0]);
                    } else {
                        a02 = qf6.a0(null, null, 2131742969, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, sye.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new wg5(context, 1, 0, false);
                }
            } else {
                frameLayout = new hj5(context, 22);
            }
        } else {
            grb grbVar = new grb(context);
            uub.h(wtb.a7, f33Var.H0, grbVar);
            grbVar.setTopPadding(17);
            grbVar.setBottomPadding(17);
            frameLayout = grbVar;
        }
        frameLayout.setLayoutParams(new bd9(-1, -2));
        return new pd9(frameLayout);
    }
}
