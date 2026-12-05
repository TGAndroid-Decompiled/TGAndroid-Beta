package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d33 extends sd9 {
    public final e33 c;

    public d33(e33 e33Var) {
        this.c = e33Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        e33 e33Var = this.c;
        if (e33Var.Q1) {
            return e33Var.P1.size() + 3;
        }
        if (e33Var.R1) {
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
    public final void t(ue9 ue9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            e33 e33Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) e33Var.P1.get(i - 3);
            long C1 = e97.C1(peer);
            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
            int i4 = e33Var.a;
            if (i3 > 0) {
                M0 = kh7.s1(i4).X1(Long.valueOf(C1));
                str = ag6.M0(2131742942, null);
            } else {
                M0 = kh7.s1(i4).M0(Long.valueOf(-C1));
                str = null;
            }
            dh5 dh5Var = (dh5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            dh5Var.e(M0, null, str, z);
            if (peer != e33Var.U1) {
                z2 = false;
            }
            dh5Var.c(z2, false);
        } else if (i2 == 2) {
            pj5 pj5Var = (pj5) view;
            pj5Var.setTextSize(15.0f);
            pj5Var.setPadding(0, 0, 0, pl.M(2.0f));
            pj5Var.setText(ag6.M0(2131743036, null).replace(":", ""));
        } else if (i2 == 1) {
            ((tsb) view).setText(pl.G2(pl.P2(ag6.M0(2131743023, null), lvb.L6, 0, new be2(this, (byte) 21), null), true, pl.M(1.0f), pl.M(1.0f)));
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        e33 e33Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = e33Var.S1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624325, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, j0f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(pl.o());
                    if (z) {
                        a0 = ag6.a0(null, null, 2131744501, new Object[0]);
                    } else {
                        a0 = ag6.a0(null, null, 2131744498, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    jwb.X(textView, lvb.G6, null);
                    u1Var.addView(textView, j0f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    jwb.X(textView2, lvb.j5, null);
                    if (z) {
                        a02 = ag6.a0(null, null, 2131743051, new Object[0]);
                    } else {
                        a02 = ag6.a0(null, null, 2131742926, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, j0f.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new dh5(context, 1, 0, false);
                }
            } else {
                frameLayout = new pj5(context, 22);
            }
        } else {
            tsb tsbVar = new tsb(context);
            jwb.h(lvb.a7, e33Var.H0, tsbVar);
            tsbVar.setTopPadding(17);
            tsbVar.setBottomPadding(17);
            frameLayout = tsbVar;
        }
        frameLayout.setLayoutParams(new ge9(-1, -2));
        return new ue9(frameLayout);
    }
}
