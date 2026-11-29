package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m23 extends t99 {
    public final n23 c;

    public m23(n23 n23Var) {
        this.c = n23Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        n23 n23Var = this.c;
        if (n23Var.U1) {
            return n23Var.T1.size() + 3;
        }
        if (n23Var.V1) {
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
    public final void t(xa9 xa9Var, int i) {
        TLObject N0;
        String str;
        boolean z;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            n23 n23Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) n23Var.T1.get(i - 3);
            long B1 = s67.B1(peer);
            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
            int i4 = n23Var.a;
            if (i3 > 0) {
                N0 = ye7.t1(i4).Y1(Long.valueOf(B1));
                str = nd6.M0(2131742969, null);
            } else {
                N0 = ye7.t1(i4).N0(Long.valueOf(-B1));
                str = null;
            }
            ue5 ue5Var = (ue5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ue5Var.e(N0, null, str, z);
            if (peer != n23Var.Y1) {
                z2 = false;
            }
            ue5Var.c(z2, false);
        } else if (i2 == 2) {
            fh5 fh5Var = (fh5) view;
            fh5Var.setTextSize(15.0f);
            fh5Var.setPadding(0, 0, 0, hm.L(2.0f));
            fh5Var.setText(nd6.M0(2131743063, null).replace(":", ""));
        } else if (i2 == 1) {
            ((job) view).setText(hm.E2(hm.N2(nd6.M0(2131743050, null), brb.L6, 0, new rd2(this, (byte) 21), null), true, hm.L(1.0f), hm.L(1.0f)));
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        n23 n23Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = n23Var.W1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624323, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, dve.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(hm.o());
                    if (z) {
                        a0 = nd6.a0(null, null, 2131744528, new Object[0]);
                    } else {
                        a0 = nd6.a0(null, null, 2131744525, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    asb.X(textView, brb.G6, null);
                    u1Var.addView(textView, dve.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    asb.X(textView2, brb.j5, null);
                    if (z) {
                        a02 = nd6.a0(null, null, 2131743078, new Object[0]);
                    } else {
                        a02 = nd6.a0(null, null, 2131742953, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, dve.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new ue5(context, 1, 0, false);
                }
            } else {
                frameLayout = new fh5(context, 22);
            }
        } else {
            job jobVar = new job(context);
            asb.h(brb.a7, n23Var.J0, jobVar);
            jobVar.setTopPadding(17);
            jobVar.setBottomPadding(17);
            frameLayout = jobVar;
        }
        frameLayout.setLayoutParams(new ja9(-1, -2));
        return new xa9(frameLayout);
    }
}
