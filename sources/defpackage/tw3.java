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
public final class tw3 extends lc9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final ww3 f;

    public tw3(ww3 ww3Var, Context context) {
        this.f = ww3Var;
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
        ww3 ww3Var = this.f;
        if (i == ww3Var.h) {
            return 1;
        }
        if (i == ww3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        ww3 ww3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    wg5 wg5Var = (wg5) view;
                    Long l = (Long) ww3Var.e.get(i - ww3Var.n);
                    long longValue = l.longValue();
                    if (vh3.D(longValue)) {
                        TLRPC.User X1 = ww3Var.getMessagesController().X1(l);
                        if (i == ww3Var.r - 1) {
                            z = false;
                        }
                        wg5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = ww3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == ww3Var.r - 1) {
                        z = false;
                    }
                    wg5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            qqb qqbVar = (qqb) view;
            qqbVar.g(-1, wtb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232579);
                this.e = context.getResources().getDrawable(2131232580);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = wtb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.x(qqbVar, drawable, i3, null, mode);
            uub.x(qqbVar, drawable2, wtb.k7, null, mode);
            qo2 qo2Var = new qo2(drawable, drawable2);
            String M02 = qf6.M0(2131745380, null);
            if (ww3Var.n == -1) {
                z = false;
            }
            qqbVar.p(M02, qo2Var, z);
            qqbVar.getImageView().setPadding(0, pl.M(7.0f), 0, 0);
            return;
        }
        grb grbVar = (grb) view;
        if (i == ww3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = ww3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) qf6.M0(2131751169, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) qf6.M0(2131751168, null));
            }
            if (mka.q.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) pl.U2(qf6.M0(2131742412, null)));
            }
            grbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        vw3 vw3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout wg5Var = new wg5(context, 0, 0, false);
                    ImageView k = en4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    wg5Var.setTag(2131296587, k);
                    if (qf6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    wg5Var.addView(k, sye.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new f8(this, wg5Var, (byte) 2));
                    uub.s(k, wtb.b9, null, PorterDuff.Mode.MULTIPLY);
                    vw3Var = wg5Var;
                } else {
                    ww3 ww3Var = this.f;
                    vw3 vw3Var2 = new vw3(ww3Var, context);
                    ww3Var.f = vw3Var2;
                    vw3Var = vw3Var2;
                }
            } else {
                FrameLayout qqbVar = new qqb(context);
                uub.h(wtb.d6, null, qqbVar);
                vw3Var = qqbVar;
            }
        } else {
            FrameLayout grbVar = new grb(context);
            uub.Z(grbVar, context, 2131231236, wtb.b7);
            vw3Var = grbVar;
        }
        return new pd9(vw3Var);
    }

    @Override
    public final void y(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        uub.h(wtb.d6, null, pd9Var.a);
    }
}
