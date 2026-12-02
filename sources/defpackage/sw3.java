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
public final class sw3 extends lc9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final vw3 f;

    public sw3(vw3 vw3Var, Context context) {
        this.f = vw3Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        vw3 vw3Var = this.f;
        if (i == vw3Var.h) {
            return 1;
        }
        if (i == vw3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        vw3 vw3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    vg5 vg5Var = (vg5) view;
                    Long l = (Long) vw3Var.e.get(i - vw3Var.n);
                    long longValue = l.longValue();
                    if (uh3.D(longValue)) {
                        TLRPC.User X1 = vw3Var.getMessagesController().X1(l);
                        if (i == vw3Var.r - 1) {
                            z = false;
                        }
                        vg5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = vw3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == vw3Var.r - 1) {
                        z = false;
                    }
                    vg5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            qqb qqbVar = (qqb) view;
            qqbVar.g(-1, xtb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232579);
                this.e = context.getResources().getDrawable(2131232580);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = xtb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vub.x(qqbVar, drawable, i3, null, mode);
            vub.x(qqbVar, drawable2, xtb.k7, null, mode);
            po2 po2Var = new po2(drawable, drawable2);
            String M02 = pf6.M0(2131745383, null);
            if (vw3Var.n == -1) {
                z = false;
            }
            qqbVar.p(M02, po2Var, z);
            qqbVar.getImageView().setPadding(0, ol.M(7.0f), 0, 0);
            return;
        }
        grb grbVar = (grb) view;
        if (i == vw3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = vw3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) pf6.M0(2131751169, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) pf6.M0(2131751168, null));
            }
            if (mka.q.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ol.T2(pf6.M0(2131742415, null)));
            }
            grbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        uw3 uw3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout vg5Var = new vg5(context, 0, 0, false);
                    ImageView k = jg4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    vg5Var.setTag(2131296587, k);
                    if (pf6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    vg5Var.addView(k, tye.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new f8(this, vg5Var, (byte) 2));
                    vub.s(k, xtb.b9, null, PorterDuff.Mode.MULTIPLY);
                    uw3Var = vg5Var;
                } else {
                    vw3 vw3Var = this.f;
                    uw3 uw3Var2 = new uw3(vw3Var, context);
                    vw3Var.f = uw3Var2;
                    uw3Var = uw3Var2;
                }
            } else {
                FrameLayout qqbVar = new qqb(context);
                vub.h(xtb.d6, null, qqbVar);
                uw3Var = qqbVar;
            }
        } else {
            FrameLayout grbVar = new grb(context);
            vub.Z(grbVar, context, 2131231236, xtb.b7);
            uw3Var = grbVar;
        }
        return new pd9(uw3Var);
    }

    @Override
    public final void y(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        vub.h(xtb.d6, null, pd9Var.a);
    }
}
