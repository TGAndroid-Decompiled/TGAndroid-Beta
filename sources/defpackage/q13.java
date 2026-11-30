package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q13 extends qa9 {
    public final r13 c;

    public q13(r13 r13Var) {
        this.c = r13Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        r13 r13Var = this.c;
        if (r13Var.U1) {
            return r13Var.T1.size() + 3;
        }
        if (r13Var.V1) {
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
    public final void t(ub9 ub9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            r13 r13Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) r13Var.T1.get(i - 3);
            long B1 = a77.B1(peer);
            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
            int i4 = r13Var.a;
            if (i3 > 0) {
                M0 = ef7.s1(i4).X1(Long.valueOf(B1));
                str = xd6.M0(2131742993, null);
            } else {
                M0 = ef7.s1(i4).M0(Long.valueOf(-B1));
                str = null;
            }
            df5 df5Var = (df5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            df5Var.e(M0, null, str, z);
            if (peer != r13Var.Y1) {
                z2 = false;
            }
            df5Var.c(z2, false);
        } else if (i2 == 2) {
            oh5 oh5Var = (oh5) view;
            oh5Var.setTextSize(15.0f);
            oh5Var.setPadding(0, 0, 0, hl.M(2.0f));
            oh5Var.setText(xd6.M0(2131743087, null).replace(":", ""));
        } else if (i2 == 1) {
            ((fpb) view).setText(hl.F2(hl.O2(xd6.M0(2131743074, null), xrb.L6, 0, new fe2(this, (byte) 19), null), true, hl.M(1.0f), hl.M(1.0f)));
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        r13 r13Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = r13Var.W1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624325, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, rwe.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(hl.o());
                    if (z) {
                        a0 = xd6.a0(null, null, 2131744552, new Object[0]);
                    } else {
                        a0 = xd6.a0(null, null, 2131744549, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    vsb.X(textView, xrb.G6, null);
                    u1Var.addView(textView, rwe.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    vsb.X(textView2, xrb.j5, null);
                    if (z) {
                        a02 = xd6.a0(null, null, 2131743102, new Object[0]);
                    } else {
                        a02 = xd6.a0(null, null, 2131742977, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, rwe.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new df5(context, 1, 0, false);
                }
            } else {
                frameLayout = new oh5(context, 22);
            }
        } else {
            fpb fpbVar = new fpb(context);
            vsb.h(xrb.a7, r13Var.J0, fpbVar);
            fpbVar.setTopPadding(17);
            fpbVar.setBottomPadding(17);
            frameLayout = fpbVar;
        }
        frameLayout.setLayoutParams(new gb9(-1, -2));
        return new ub9(frameLayout);
    }
}
