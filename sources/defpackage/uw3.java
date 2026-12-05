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
public final class uw3 extends sd9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final xw3 f;

    public uw3(xw3 xw3Var, Context context) {
        this.f = xw3Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        xw3 xw3Var = this.f;
        if (i == xw3Var.h) {
            return 1;
        }
        if (i == xw3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        xw3 xw3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    dh5 dh5Var = (dh5) view;
                    Long l = (Long) xw3Var.e.get(i - xw3Var.n);
                    long longValue = l.longValue();
                    if (uh3.D(longValue)) {
                        TLRPC.User X1 = xw3Var.getMessagesController().X1(l);
                        if (i == xw3Var.r - 1) {
                            z = false;
                        }
                        dh5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = xw3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == xw3Var.r - 1) {
                        z = false;
                    }
                    dh5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            dsb dsbVar = (dsb) view;
            dsbVar.g(-1, lvb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232583);
                this.e = context.getResources().getDrawable(2131232584);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = lvb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            jwb.x(dsbVar, drawable, i3, null, mode);
            jwb.x(dsbVar, drawable2, lvb.k7, null, mode);
            qo2 qo2Var = new qo2(drawable, drawable2);
            String M02 = ag6.M0(2131745340, null);
            if (xw3Var.n == -1) {
                z = false;
            }
            dsbVar.p(M02, qo2Var, z);
            dsbVar.getImageView().setPadding(0, pl.M(7.0f), 0, 0);
            return;
        }
        tsb tsbVar = (tsb) view;
        if (i == xw3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = xw3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) ag6.M0(2131751169, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) ag6.M0(2131751168, null));
            }
            if (tla.q.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) pl.U2(ag6.M0(2131742370, null)));
            }
            tsbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        ww3 ww3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout dh5Var = new dh5(context, 0, 0, false);
                    ImageView k = tg4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    dh5Var.setTag(2131296587, k);
                    if (ag6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    dh5Var.addView(k, j0f.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new g8(this, dh5Var, (byte) 2));
                    jwb.s(k, lvb.b9, null, PorterDuff.Mode.MULTIPLY);
                    ww3Var = dh5Var;
                } else {
                    xw3 xw3Var = this.f;
                    ww3 ww3Var2 = new ww3(xw3Var, context);
                    xw3Var.f = ww3Var2;
                    ww3Var = ww3Var2;
                }
            } else {
                FrameLayout dsbVar = new dsb(context);
                jwb.h(lvb.d6, null, dsbVar);
                ww3Var = dsbVar;
            }
        } else {
            FrameLayout tsbVar = new tsb(context);
            jwb.Z(tsbVar, context, 2131231236, lvb.b7);
            ww3Var = tsbVar;
        }
        return new ue9(ww3Var);
    }

    @Override
    public final void y(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        jwb.h(lvb.d6, null, ue9Var.a);
    }
}
