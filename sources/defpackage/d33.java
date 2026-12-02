package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d33 extends lc9 {
    public final e33 c;

    public d33(e33 e33Var) {
        this.c = e33Var;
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
    public final void t(pd9 pd9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            e33 e33Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) e33Var.P1.get(i - 3);
            long B1 = t87.B1(peer);
            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
            int i4 = e33Var.a;
            if (i3 > 0) {
                M0 = zg7.s1(i4).X1(Long.valueOf(B1));
                str = pf6.M0(2131742987, null);
            } else {
                M0 = zg7.s1(i4).M0(Long.valueOf(-B1));
                str = null;
            }
            vg5 vg5Var = (vg5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            vg5Var.e(M0, null, str, z);
            if (peer != e33Var.U1) {
                z2 = false;
            }
            vg5Var.c(z2, false);
        } else if (i2 == 2) {
            gj5 gj5Var = (gj5) view;
            gj5Var.setTextSize(15.0f);
            gj5Var.setPadding(0, 0, 0, ol.M(2.0f));
            gj5Var.setText(pf6.M0(2131743081, null).replace(":", ""));
        } else if (i2 == 1) {
            ((grb) view).setText(ol.F2(ol.O2(pf6.M0(2131743068, null), xtb.L6, 0, new be2(this, (byte) 21), null), true, ol.M(1.0f), ol.M(1.0f)));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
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
                    u1Var.addView(imageView, tye.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(ol.o());
                    if (z) {
                        a0 = pf6.a0(null, null, 2131744546, new Object[0]);
                    } else {
                        a0 = pf6.a0(null, null, 2131744543, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    vub.X(textView, xtb.G6, null);
                    u1Var.addView(textView, tye.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    vub.X(textView2, xtb.j5, null);
                    if (z) {
                        a02 = pf6.a0(null, null, 2131743096, new Object[0]);
                    } else {
                        a02 = pf6.a0(null, null, 2131742971, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, tye.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new vg5(context, 1, 0, false);
                }
            } else {
                frameLayout = new gj5(context, 22);
            }
        } else {
            grb grbVar = new grb(context);
            vub.h(xtb.a7, e33Var.H0, grbVar);
            grbVar.setTopPadding(17);
            grbVar.setBottomPadding(17);
            frameLayout = grbVar;
        }
        frameLayout.setLayoutParams(new bd9(-1, -2));
        return new pd9(frameLayout);
    }
}
