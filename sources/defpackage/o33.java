package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o33 extends gf9 {
    public final p33 c;

    public o33(p33 p33Var) {
        this.c = p33Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        p33 p33Var = this.c;
        if (p33Var.Q1) {
            return p33Var.P1.size() + 3;
        }
        if (p33Var.R1) {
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
    public final void t(ig9 ig9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            p33 p33Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) p33Var.P1.get(i - 3);
            long C1 = pa7.C1(peer);
            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
            int i4 = p33Var.a;
            if (i3 > 0) {
                M0 = xi7.s1(i4).X1(Long.valueOf(C1));
                str = kh6.M0(2131742934, null);
            } else {
                M0 = xi7.s1(i4).M0(Long.valueOf(-C1));
                str = null;
            }
            ni5 ni5Var = (ni5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ni5Var.e(M0, null, str, z);
            if (peer != p33Var.U1) {
                z2 = false;
            }
            ni5Var.c(z2, false);
        } else if (i2 == 2) {
            zk5 zk5Var = (zk5) view;
            zk5Var.setTextSize(15.0f);
            zk5Var.setPadding(0, 0, 0, bm.M(2.0f));
            zk5Var.setText(kh6.M0(2131743028, null).replace(":", ""));
        } else if (i2 == 1) {
            ((wtb) view).setText(bm.H2(bm.Q2(kh6.M0(2131743015, null), nwb.L6, 0, new ab2(this, (byte) 23), null), true, bm.M(1.0f), bm.M(1.0f)));
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        p33 p33Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = p33Var.S1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624326, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, k1f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    if (z) {
                        a0 = kh6.a0(null, null, 2131744493, new Object[0]);
                    } else {
                        a0 = kh6.a0(null, null, 2131744490, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    lxb.X(textView, nwb.G6, null);
                    u1Var.addView(textView, k1f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    lxb.X(textView2, nwb.j5, null);
                    if (z) {
                        a02 = kh6.a0(null, null, 2131743043, new Object[0]);
                    } else {
                        a02 = kh6.a0(null, null, 2131742918, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, k1f.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new ni5(context, 1, 0, false);
                }
            } else {
                frameLayout = new zk5(context, 22);
            }
        } else {
            wtb wtbVar = new wtb(context);
            lxb.h(nwb.a7, p33Var.H0, wtbVar);
            wtbVar.setTopPadding(17);
            wtbVar.setBottomPadding(17);
            frameLayout = wtbVar;
        }
        frameLayout.setLayoutParams(new uf9(-1, -2));
        return new ig9(frameLayout);
    }
}
