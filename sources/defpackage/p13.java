package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p13 extends k99 {
    public final q13 c;

    public p13(q13 q13Var) {
        this.c = q13Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        q13 q13Var = this.c;
        if (q13Var.U1) {
            return q13Var.T1.size() + 3;
        }
        if (q13Var.V1) {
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
    public final void t(na9 na9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = na9Var.f;
        View view = na9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            q13 q13Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) q13Var.T1.get(i - 3);
            long B1 = y57.B1(peer);
            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
            int i4 = q13Var.a;
            if (i3 > 0) {
                M0 = ce7.s1(i4).X1(Long.valueOf(B1));
                str = sc6.M0(2131742993, null);
            } else {
                M0 = ce7.s1(i4).M0(Long.valueOf(-B1));
                str = null;
            }
            zd5 zd5Var = (zd5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            zd5Var.e(M0, null, str, z);
            if (peer != q13Var.Y1) {
                z2 = false;
            }
            zd5Var.c(z2, false);
        } else if (i2 == 2) {
            kg5 kg5Var = (kg5) view;
            kg5Var.setTextSize(15.0f);
            kg5Var.setPadding(0, 0, 0, gl.M(2.0f));
            kg5Var.setText(sc6.M0(2131743087, null).replace(":", ""));
        } else if (i2 == 1) {
            ((xnb) view).setText(gl.F2(gl.O2(sc6.M0(2131743074, null), pqb.L6, 0, new ee2(this, (byte) 19), null), true, gl.M(1.0f), gl.M(1.0f)));
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        q13 q13Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = q13Var.W1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624325, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, que.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(gl.o());
                    if (z) {
                        a0 = sc6.a0(null, null, 2131744552, new Object[0]);
                    } else {
                        a0 = sc6.a0(null, null, 2131744549, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    nrb.X(textView, pqb.G6, null);
                    u1Var.addView(textView, que.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    nrb.X(textView2, pqb.j5, null);
                    if (z) {
                        a02 = sc6.a0(null, null, 2131743102, new Object[0]);
                    } else {
                        a02 = sc6.a0(null, null, 2131742977, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, que.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new zd5(context, 1, 0, false);
                }
            } else {
                frameLayout = new kg5(context, 22);
            }
        } else {
            xnb xnbVar = new xnb(context);
            nrb.h(pqb.a7, q13Var.J0, xnbVar);
            xnbVar.setTopPadding(17);
            xnbVar.setBottomPadding(17);
            frameLayout = xnbVar;
        }
        frameLayout.setLayoutParams(new z99(-1, -2));
        return new na9(frameLayout);
    }
}
