package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class ox3 extends zf9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final rx3 f;

    public ox3(rx3 rx3Var, Context context) {
        this.f = rx3Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.f.w;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        rx3 rx3Var = this.f;
        if (i == rx3Var.h) {
            return 1;
        }
        if (i == rx3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        rx3 rx3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    hj5 hj5Var = (hj5) view;
                    Long l = (Long) rx3Var.e.get(i - rx3Var.n);
                    long longValue = l.longValue();
                    if (ri3.D(longValue)) {
                        TLRPC.User X1 = rx3Var.getMessagesController().X1(l);
                        if (i == rx3Var.r - 1) {
                            z = false;
                        }
                        hj5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = rx3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == rx3Var.r - 1) {
                        z = false;
                    }
                    hj5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            pub pubVar = (pub) view;
            pubVar.g(-1, vxb.k6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232585);
                this.e = context.getResources().getDrawable(2131232586);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = vxb.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            xyb.x(pubVar, drawable, i3, null, mode);
            xyb.x(pubVar, drawable2, vxb.e7, null, mode);
            lp2 lp2Var = new lp2(drawable, drawable2);
            String M02 = fi6.M0(2131745302, null);
            if (rx3Var.n == -1) {
                z = false;
            }
            pubVar.p(M02, lp2Var, z);
            pubVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
            return;
        }
        fvb fvbVar = (fvb) view;
        if (i == rx3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = rx3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) fi6.M0(2131751171, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) fi6.M0(2131751170, null));
            }
            if (doa.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.V2(fi6.M0(2131742328, null)));
            }
            fvbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        qx3 qx3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout hj5Var = new hj5(context, 0, 0, false);
                    ImageView k = go4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    hj5Var.setTag(2131296587, k);
                    if (fi6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    hj5Var.addView(k, x2f.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new h8(this, hj5Var, (byte) 2));
                    xyb.s(k, vxb.V8, null, PorterDuff.Mode.MULTIPLY);
                    qx3Var = hj5Var;
                } else {
                    rx3 rx3Var = this.f;
                    qx3 qx3Var2 = new qx3(rx3Var, context);
                    rx3Var.f = qx3Var2;
                    qx3Var = qx3Var2;
                }
            } else {
                FrameLayout pubVar = new pub(context);
                xyb.h(vxb.X5, null, pubVar);
                qx3Var = pubVar;
            }
        } else {
            FrameLayout fvbVar = new fvb(context);
            xyb.Z(fvbVar, context, 2131231236, vxb.V6);
            qx3Var = fvbVar;
        }
        return new bh9(qx3Var);
    }

    @Override
    public final void y(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        xyb.h(vxb.X5, null, bh9Var.a);
    }
}
