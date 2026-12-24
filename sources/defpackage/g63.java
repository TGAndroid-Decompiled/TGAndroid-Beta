package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g63 extends to9 {
    public final h63 c;

    public g63(h63 h63Var) {
        this.c = h63Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        h63 h63Var = this.c;
        if (h63Var.T1) {
            return h63Var.S1.size() + 3;
        }
        if (h63Var.U1) {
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
    public final void t(vp9 vp9Var, int i) {
        TLObject N0;
        String str;
        boolean z;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            h63 h63Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) h63Var.S1.get(i - 3);
            long F1 = fi7.F1(peer);
            int i3 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
            int i4 = h63Var.a;
            if (i3 > 0) {
                N0 = pq7.v1(i4).a2(Long.valueOf(F1));
                str = xo6.M0(2131742791, null);
            } else {
                N0 = pq7.v1(i4).N0(Long.valueOf(-F1));
                str = null;
            }
            mp5 mp5Var = (mp5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            mp5Var.e(N0, null, str, z);
            if (peer != h63Var.X1) {
                z2 = false;
            }
            mp5Var.c(z2, false);
        } else if (i2 == 2) {
            xr5 xr5Var = (xr5) view;
            xr5Var.setTextSize(15.0f);
            xr5Var.setPadding(0, 0, 0, cn.M(2.0f));
            xr5Var.setText(xo6.M0(2131742885, null).replace(":", ""));
        } else if (i2 == 1) {
            ((s5c) view).setText(cn.I2(cn.R2(xo6.M0(2131742872, null), l8c.F6, 0, new mg2(this, (byte) 22), null), true, cn.M(1.0f), cn.M(1.0f)));
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        h63 h63Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = h63Var.V1;
                    ?? t1Var = new t1((byte) 5, context, false);
                    t1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624340, 112, 112, null);
                    imageView.d();
                    t1Var.addView(imageView, mgf.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(cn.o());
                    if (z) {
                        a0 = xo6.a0(null, null, 2131744353, new Object[0]);
                    } else {
                        a0 = xo6.a0(null, null, 2131744350, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    n9c.X(textView, l8c.A6, null);
                    t1Var.addView(textView, mgf.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    n9c.X(textView2, l8c.d5, null);
                    if (z) {
                        a02 = xo6.a0(null, null, 2131742900, new Object[0]);
                    } else {
                        a02 = xo6.a0(null, null, 2131742775, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var.addView(textView2, mgf.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = t1Var;
                } else {
                    frameLayout = new mp5(context, 1, 0, false);
                }
            } else {
                frameLayout = new xr5(context, 22);
            }
        } else {
            s5c s5cVar = new s5c(context);
            n9c.h(l8c.U6, h63Var.K0, s5cVar);
            s5cVar.setTopPadding(17);
            s5cVar.setBottomPadding(17);
            frameLayout = s5cVar;
        }
        frameLayout.setLayoutParams(new hp9(-1, -2));
        return new vp9(frameLayout);
    }
}
