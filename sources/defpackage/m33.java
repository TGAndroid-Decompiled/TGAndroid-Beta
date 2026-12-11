package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m33 extends xe9 {
    public final n33 c;

    public m33(n33 n33Var) {
        this.c = n33Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        n33 n33Var = this.c;
        if (n33Var.Q1) {
            return n33Var.P1.size() + 3;
        }
        if (n33Var.R1) {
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
    public final void t(zf9 zf9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            n33 n33Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) n33Var.P1.get(i - 3);
            long C1 = ca7.C1(peer);
            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
            int i4 = n33Var.a;
            if (i3 > 0) {
                M0 = li7.s1(i4).X1(Long.valueOf(C1));
                str = jh6.M0(2131742920, null);
            } else {
                M0 = li7.s1(i4).M0(Long.valueOf(-C1));
                str = null;
            }
            mi5 mi5Var = (mi5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            mi5Var.e(M0, null, str, z);
            if (peer != n33Var.U1) {
                z2 = false;
            }
            mi5Var.c(z2, false);
        } else if (i2 == 2) {
            yk5 yk5Var = (yk5) view;
            yk5Var.setTextSize(15.0f);
            yk5Var.setPadding(0, 0, 0, am.M(2.0f));
            yk5Var.setText(jh6.M0(2131743014, null).replace(":", ""));
        } else if (i2 == 1) {
            ((rtb) view).setText(am.H2(am.Q2(jh6.M0(2131743001, null), jwb.L6, 0, new je2(this, (byte) 21), null), true, am.M(1.0f), am.M(1.0f)));
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        n33 n33Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = n33Var.S1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624326, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, b1f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(am.o());
                    if (z) {
                        a0 = jh6.a0(null, null, 2131744479, new Object[0]);
                    } else {
                        a0 = jh6.a0(null, null, 2131744476, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    hxb.X(textView, jwb.G6, null);
                    u1Var.addView(textView, b1f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    hxb.X(textView2, jwb.j5, null);
                    if (z) {
                        a02 = jh6.a0(null, null, 2131743029, new Object[0]);
                    } else {
                        a02 = jh6.a0(null, null, 2131742904, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, b1f.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new mi5(context, 1, 0, false);
                }
            } else {
                frameLayout = new yk5(context, 22);
            }
        } else {
            rtb rtbVar = new rtb(context);
            hxb.h(jwb.a7, n33Var.H0, rtbVar);
            rtbVar.setTopPadding(17);
            rtbVar.setBottomPadding(17);
            frameLayout = rtbVar;
        }
        frameLayout.setLayoutParams(new lf9(-1, -2));
        return new zf9(frameLayout);
    }
}
