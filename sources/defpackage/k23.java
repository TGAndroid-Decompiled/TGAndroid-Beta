package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k23 extends tb9 {
    public final l23 c;

    public k23(l23 l23Var) {
        this.c = l23Var;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        l23 l23Var = this.c;
        if (l23Var.Q1) {
            return l23Var.P1.size() + 3;
        }
        if (l23Var.R1) {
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
    public final void t(zc9 zc9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            l23 l23Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) l23Var.P1.get(i - 3);
            long B1 = z77.B1(peer);
            int i3 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
            int i4 = l23Var.a;
            if (i3 > 0) {
                M0 = fg7.s1(i4).X1(Long.valueOf(B1));
                str = ue6.M0(2131742991, null);
            } else {
                M0 = fg7.s1(i4).M0(Long.valueOf(-B1));
                str = null;
            }
            ag5 ag5Var = (ag5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ag5Var.e(M0, null, str, z);
            if (peer != l23Var.U1) {
                z2 = false;
            }
            ag5Var.c(z2, false);
        } else if (i2 == 2) {
            li5 li5Var = (li5) view;
            li5Var.setTextSize(15.0f);
            li5Var.setPadding(0, 0, 0, gl.M(2.0f));
            li5Var.setText(ue6.M0(2131743085, null).replace(":", ""));
        } else if (i2 == 1) {
            ((nqb) view).setText(gl.F2(gl.O2(ue6.M0(2131743072, null), etb.L6, 0, new od2(this, (byte) 21), null), true, gl.M(1.0f), gl.M(1.0f)));
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        l23 l23Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = l23Var.S1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624325, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, vxe.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(gl.o());
                    if (z) {
                        a0 = ue6.a0(null, null, 2131744550, new Object[0]);
                    } else {
                        a0 = ue6.a0(null, null, 2131744547, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    cub.X(textView, etb.G6, null);
                    u1Var.addView(textView, vxe.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    cub.X(textView2, etb.j5, null);
                    if (z) {
                        a02 = ue6.a0(null, null, 2131743100, new Object[0]);
                    } else {
                        a02 = ue6.a0(null, null, 2131742975, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, vxe.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new ag5(context, 1, 0, false);
                }
            } else {
                frameLayout = new li5(context, 22);
            }
        } else {
            nqb nqbVar = new nqb(context);
            cub.h(etb.a7, l23Var.H0, nqbVar);
            nqbVar.setTopPadding(17);
            nqbVar.setBottomPadding(17);
            frameLayout = nqbVar;
        }
        frameLayout.setLayoutParams(new lc9(-1, -2));
        return new zc9(frameLayout);
    }
}
