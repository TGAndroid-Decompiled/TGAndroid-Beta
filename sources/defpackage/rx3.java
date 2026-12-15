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
public final class rx3 extends fg9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final ux3 f;

    public rx3(ux3 ux3Var, Context context) {
        this.f = ux3Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
        ux3 ux3Var = this.f;
        if (i == ux3Var.h) {
            return 1;
        }
        if (i == ux3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        ux3 ux3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    mj5 mj5Var = (mj5) view;
                    Long l = (Long) ux3Var.e.get(i - ux3Var.n);
                    long longValue = l.longValue();
                    if (si3.D(longValue)) {
                        TLRPC.User X1 = ux3Var.getMessagesController().X1(l);
                        if (i == ux3Var.r - 1) {
                            z = false;
                        }
                        mj5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = ux3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == ux3Var.r - 1) {
                        z = false;
                    }
                    mj5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            avb avbVar = (avb) view;
            avbVar.g(-1, gyb.k6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232585);
                this.e = context.getResources().getDrawable(2131232586);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = gyb.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            izb.x(avbVar, drawable, i3, null, mode);
            izb.x(avbVar, drawable2, gyb.e7, null, mode);
            lp2 lp2Var = new lp2(drawable, drawable2);
            String M02 = ki6.M0(2131745302, null);
            if (ux3Var.n == -1) {
                z = false;
            }
            avbVar.p(M02, lp2Var, z);
            avbVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
            return;
        }
        qvb qvbVar = (qvb) view;
        if (i == ux3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = ux3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131751171, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131751170, null));
            }
            if (joa.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.V2(ki6.M0(2131742328, null)));
            }
            qvbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        tx3 tx3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout mj5Var = new mj5(context, 0, 0, false);
                    ImageView k = jo4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    mj5Var.setTag(2131296587, k);
                    if (ki6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    mj5Var.addView(k, l3f.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new h8(this, mj5Var, (byte) 2));
                    izb.s(k, gyb.V8, null, PorterDuff.Mode.MULTIPLY);
                    tx3Var = mj5Var;
                } else {
                    ux3 ux3Var = this.f;
                    tx3 tx3Var2 = new tx3(ux3Var, context);
                    ux3Var.f = tx3Var2;
                    tx3Var = tx3Var2;
                }
            } else {
                FrameLayout avbVar = new avb(context);
                izb.h(gyb.X5, null, avbVar);
                tx3Var = avbVar;
            }
        } else {
            FrameLayout qvbVar = new qvb(context);
            izb.Z(qvbVar, context, 2131231236, gyb.V6);
            tx3Var = qvbVar;
        }
        return new hh9(tx3Var);
    }

    @Override
    public final void y(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        izb.h(gyb.X5, null, hh9Var.a);
    }
}
