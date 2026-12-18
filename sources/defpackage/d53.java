package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d53 extends an9 {
    public final e53 c;

    public d53(e53 e53Var) {
        this.c = e53Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        e53 e53Var = this.c;
        if (e53Var.T1) {
            return e53Var.S1.size() + 3;
        }
        if (e53Var.U1) {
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
    public final void t(co9 co9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = co9Var.f;
        View view = co9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            e53 e53Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) e53Var.S1.get(i - 3);
            long C1 = ug7.C1(peer);
            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
            int i4 = e53Var.a;
            if (i3 > 0) {
                M0 = ep7.s1(i4).X1(Long.valueOf(C1));
                str = on6.M0(2131742867, null);
            } else {
                M0 = ep7.s1(i4).M0(Long.valueOf(-C1));
                str = null;
            }
            fo5 fo5Var = (fo5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            fo5Var.e(M0, null, str, z);
            if (peer != e53Var.X1) {
                z2 = false;
            }
            fo5Var.c(z2, false);
        } else if (i2 == 2) {
            qq5 qq5Var = (qq5) view;
            qq5Var.setTextSize(15.0f);
            qq5Var.setPadding(0, 0, 0, cm.M(2.0f));
            qq5Var.setText(on6.M0(2131742961, null).replace(":", ""));
        } else if (i2 == 1) {
            ((r3c) view).setText(cm.H2(cm.Q2(on6.M0(2131742948, null), j6c.F6, 0, new og2(this, (byte) 20), null), true, cm.M(1.0f), cm.M(1.0f)));
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        e53 e53Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = e53Var.V1;
                    ?? t1Var = new t1((byte) 5, context, false);
                    t1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624339, 112, 112, null);
                    imageView.d();
                    t1Var.addView(imageView, zdf.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(cm.o());
                    if (z) {
                        a0 = on6.a0(null, null, 2131744427, new Object[0]);
                    } else {
                        a0 = on6.a0(null, null, 2131744424, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    m7c.X(textView, j6c.A6, null);
                    t1Var.addView(textView, zdf.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    m7c.X(textView2, j6c.d5, null);
                    if (z) {
                        a02 = on6.a0(null, null, 2131742976, new Object[0]);
                    } else {
                        a02 = on6.a0(null, null, 2131742851, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var.addView(textView2, zdf.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = t1Var;
                } else {
                    frameLayout = new fo5(context, 1, 0, false);
                }
            } else {
                frameLayout = new qq5(context, 22);
            }
        } else {
            r3c r3cVar = new r3c(context);
            m7c.h(j6c.U6, e53Var.K0, r3cVar);
            r3cVar.setTopPadding(17);
            r3cVar.setBottomPadding(17);
            frameLayout = r3cVar;
        }
        frameLayout.setLayoutParams(new on9(-1, -2));
        return new co9(frameLayout);
    }
}
