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
public final class qx3 extends cg9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final tx3 f;

    public qx3(tx3 tx3Var, Context context) {
        this.f = tx3Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
        tx3 tx3Var = this.f;
        if (i == tx3Var.h) {
            return 1;
        }
        if (i == tx3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        tx3 tx3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    jj5 jj5Var = (jj5) view;
                    Long l = (Long) tx3Var.e.get(i - tx3Var.n);
                    long longValue = l.longValue();
                    if (si3.D(longValue)) {
                        TLRPC.User X1 = tx3Var.getMessagesController().X1(l);
                        if (i == tx3Var.r - 1) {
                            z = false;
                        }
                        jj5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = tx3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == tx3Var.r - 1) {
                        z = false;
                    }
                    jj5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            wub wubVar = (wub) view;
            wubVar.g(-1, cyb.k6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232585);
                this.e = context.getResources().getDrawable(2131232586);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = cyb.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ezb.x(wubVar, drawable, i3, null, mode);
            ezb.x(wubVar, drawable2, cyb.e7, null, mode);
            lp2 lp2Var = new lp2(drawable, drawable2);
            String M02 = hi6.M0(2131745302, null);
            if (tx3Var.n == -1) {
                z = false;
            }
            wubVar.p(M02, lp2Var, z);
            wubVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
            return;
        }
        mvb mvbVar = (mvb) view;
        if (i == tx3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = tx3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) hi6.M0(2131751171, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) hi6.M0(2131751170, null));
            }
            if (goa.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.V2(hi6.M0(2131742328, null)));
            }
            mvbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        sx3 sx3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout jj5Var = new jj5(context, 0, 0, false);
                    ImageView k = io4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    jj5Var.setTag(2131296587, k);
                    if (hi6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    jj5Var.addView(k, h3f.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new h8(this, jj5Var, (byte) 2));
                    ezb.s(k, cyb.V8, null, PorterDuff.Mode.MULTIPLY);
                    sx3Var = jj5Var;
                } else {
                    tx3 tx3Var = this.f;
                    sx3 sx3Var2 = new sx3(tx3Var, context);
                    tx3Var.f = sx3Var2;
                    sx3Var = sx3Var2;
                }
            } else {
                FrameLayout wubVar = new wub(context);
                ezb.h(cyb.X5, null, wubVar);
                sx3Var = wubVar;
            }
        } else {
            FrameLayout mvbVar = new mvb(context);
            ezb.Z(mvbVar, context, 2131231236, cyb.V6);
            sx3Var = mvbVar;
        }
        return new eh9(sx3Var);
    }

    @Override
    public final void y(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        ezb.h(cyb.X5, null, eh9Var.a);
    }
}
