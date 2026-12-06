package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i33 extends be9 {
    public final j33 c;

    public i33(j33 j33Var) {
        this.c = j33Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        j33 j33Var = this.c;
        if (j33Var.Q1) {
            return j33Var.P1.size() + 3;
        }
        if (j33Var.R1) {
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
    public final void t(ef9 ef9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            j33 j33Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) j33Var.P1.get(i - 3);
            long C1 = k97.C1(peer);
            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
            int i4 = j33Var.a;
            if (i3 > 0) {
                M0 = qh7.s1(i4).X1(Long.valueOf(C1));
                str = fg6.M0(2131742943, null);
            } else {
                M0 = qh7.s1(i4).M0(Long.valueOf(-C1));
                str = null;
            }
            jh5 jh5Var = (jh5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            jh5Var.e(M0, null, str, z);
            if (peer != j33Var.U1) {
                z2 = false;
            }
            jh5Var.c(z2, false);
        } else if (i2 == 2) {
            vj5 vj5Var = (vj5) view;
            vj5Var.setTextSize(15.0f);
            vj5Var.setPadding(0, 0, 0, ul.M(2.0f));
            vj5Var.setText(fg6.M0(2131743037, null).replace(":", ""));
        } else if (i2 == 1) {
            ((atb) view).setText(ul.G2(ul.P2(fg6.M0(2131743024, null), svb.L6, 0, new ge2(this, (byte) 21), null), true, ul.M(1.0f), ul.M(1.0f)));
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        j33 j33Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = j33Var.S1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624326, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, n0f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(ul.o());
                    if (z) {
                        a0 = fg6.a0(null, null, 2131744502, new Object[0]);
                    } else {
                        a0 = fg6.a0(null, null, 2131744499, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    qwb.X(textView, svb.G6, null);
                    u1Var.addView(textView, n0f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    qwb.X(textView2, svb.j5, null);
                    if (z) {
                        a02 = fg6.a0(null, null, 2131743052, new Object[0]);
                    } else {
                        a02 = fg6.a0(null, null, 2131742927, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, n0f.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new jh5(context, 1, 0, false);
                }
            } else {
                frameLayout = new vj5(context, 22);
            }
        } else {
            atb atbVar = new atb(context);
            qwb.h(svb.a7, j33Var.H0, atbVar);
            atbVar.setTopPadding(17);
            atbVar.setBottomPadding(17);
            frameLayout = atbVar;
        }
        frameLayout.setLayoutParams(new qe9(-1, -2));
        return new ef9(frameLayout);
    }
}
