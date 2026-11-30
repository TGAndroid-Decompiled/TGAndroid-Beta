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
public final class bv3 extends qa9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final ev3 f;

    public bv3(ev3 ev3Var, Context context) {
        this.f = ev3Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
        ev3 ev3Var = this.f;
        if (i == ev3Var.h) {
            return 1;
        }
        if (i == ev3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        ev3 ev3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    df5 df5Var = (df5) view;
                    Long l = (Long) ev3Var.e.get(i - ev3Var.n);
                    long longValue = l.longValue();
                    if (ig3.D(longValue)) {
                        TLRPC.User X1 = ev3Var.getMessagesController().X1(l);
                        if (i == ev3Var.r - 1) {
                            z = false;
                        }
                        df5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = ev3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == ev3Var.r - 1) {
                        z = false;
                    }
                    df5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            pob pobVar = (pob) view;
            pobVar.g(-1, xrb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232578);
                this.e = context.getResources().getDrawable(2131232579);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = xrb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vsb.x(pobVar, drawable, i3, null, mode);
            vsb.x(pobVar, drawable2, xrb.k7, null, mode);
            jn2 jn2Var = new jn2(drawable, drawable2);
            String M02 = xd6.M0(2131745388, null);
            if (ev3Var.n == -1) {
                z = false;
            }
            pobVar.p(M02, jn2Var, z);
            pobVar.getImageView().setPadding(0, hl.M(7.0f), 0, 0);
            return;
        }
        fpb fpbVar = (fpb) view;
        if (i == ev3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = ev3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) xd6.M0(2131751169, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) xd6.M0(2131751168, null));
            }
            if (qia.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) hl.T2(xd6.M0(2131742421, null)));
            }
            fpbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        dv3 dv3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout df5Var = new df5(context, 0, 0, false);
                    ImageView k = se4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    df5Var.setTag(2131296587, k);
                    if (xd6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    df5Var.addView(k, rwe.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new f8(this, df5Var, (byte) 2));
                    vsb.s(k, xrb.b9, null, PorterDuff.Mode.MULTIPLY);
                    dv3Var = df5Var;
                } else {
                    ev3 ev3Var = this.f;
                    dv3 dv3Var2 = new dv3(ev3Var, context);
                    ev3Var.f = dv3Var2;
                    dv3Var = dv3Var2;
                }
            } else {
                FrameLayout pobVar = new pob(context);
                vsb.h(xrb.d6, null, pobVar);
                dv3Var = pobVar;
            }
        } else {
            FrameLayout fpbVar = new fpb(context);
            vsb.Z(fpbVar, context, 2131231236, xrb.b7);
            dv3Var = fpbVar;
        }
        return new ub9(dv3Var);
    }

    @Override
    public final void y(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        vsb.h(xrb.d6, null, ub9Var.a);
    }
}
