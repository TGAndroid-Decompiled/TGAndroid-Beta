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
public final class sw3 extends kc9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final vw3 f;

    public sw3(vw3 vw3Var, Context context) {
        this.f = vw3Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        vw3 vw3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    ug5 ug5Var = (ug5) view;
                    Long l = (Long) vw3Var.e.get(i - vw3Var.n);
                    long longValue = l.longValue();
                    if (uh3.D(longValue)) {
                        TLRPC.User X1 = vw3Var.getMessagesController().X1(l);
                        if (i == vw3Var.r - 1) {
                            z = false;
                        }
                        ug5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = vw3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == vw3Var.r - 1) {
                        z = false;
                    }
                    ug5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            pqb pqbVar = (pqb) view;
            pqbVar.g(-1, wtb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232579);
                this.e = context.getResources().getDrawable(2131232580);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = wtb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.x(pqbVar, drawable, i3, null, mode);
            uub.x(pqbVar, drawable2, wtb.k7, null, mode);
            po2 po2Var = new po2(drawable, drawable2);
            String M02 = of6.M0(2131745383, null);
            if (vw3Var.n == -1) {
                z = false;
            }
            pqbVar.p(M02, po2Var, z);
            pqbVar.getImageView().setPadding(0, ol.M(7.0f), 0, 0);
            return;
        }
        frb frbVar = (frb) view;
        if (i == vw3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = vw3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) of6.M0(2131751169, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) of6.M0(2131751168, null));
            }
            if (lka.q.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ol.T2(of6.M0(2131742415, null)));
            }
            frbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        uw3 uw3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout ug5Var = new ug5(context, 0, 0, false);
                    ImageView k = ig4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    ug5Var.setTag(2131296587, k);
                    if (of6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    ug5Var.addView(k, sye.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new f8(this, ug5Var, (byte) 2));
                    uub.s(k, wtb.b9, null, PorterDuff.Mode.MULTIPLY);
                    uw3Var = ug5Var;
                } else {
                    vw3 vw3Var = this.f;
                    uw3 uw3Var2 = new uw3(vw3Var, context);
                    vw3Var.f = uw3Var2;
                    uw3Var = uw3Var2;
                }
            } else {
                FrameLayout pqbVar = new pqb(context);
                uub.h(wtb.d6, null, pqbVar);
                uw3Var = pqbVar;
            }
        } else {
            FrameLayout frbVar = new frb(context);
            uub.Z(frbVar, context, 2131231236, wtb.b7);
            uw3Var = frbVar;
        }
        return new od9(uw3Var);
    }

    @Override
    public final void y(od9 od9Var) {
        int i = od9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        uub.h(wtb.d6, null, od9Var.a);
    }
}
