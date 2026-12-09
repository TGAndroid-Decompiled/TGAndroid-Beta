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
public final class cx3 extends gf9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final fx3 f;

    public cx3(fx3 fx3Var, Context context) {
        this.f = fx3Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        fx3 fx3Var = this.f;
        if (i == fx3Var.h) {
            return 1;
        }
        if (i == fx3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        fx3 fx3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    ni5 ni5Var = (ni5) view;
                    Long l = (Long) fx3Var.e.get(i - fx3Var.n);
                    long longValue = l.longValue();
                    if (gi3.D(longValue)) {
                        TLRPC.User X1 = fx3Var.getMessagesController().X1(l);
                        if (i == fx3Var.r - 1) {
                            z = false;
                        }
                        ni5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = fx3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == fx3Var.r - 1) {
                        z = false;
                    }
                    ni5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            gtb gtbVar = (gtb) view;
            gtbVar.g(-1, nwb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232585);
                this.e = context.getResources().getDrawable(2131232586);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = nwb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            lxb.x(gtbVar, drawable, i3, null, mode);
            lxb.x(gtbVar, drawable2, nwb.k7, null, mode);
            zo2 zo2Var = new zo2(drawable, drawable2);
            String M02 = kh6.M0(2131745332, null);
            if (fx3Var.n == -1) {
                z = false;
            }
            gtbVar.p(M02, zo2Var, z);
            gtbVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
            return;
        }
        wtb wtbVar = (wtb) view;
        if (i == fx3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = fx3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) kh6.M0(2131751170, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) kh6.M0(2131751169, null));
            }
            if (bna.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.V2(kh6.M0(2131742362, null)));
            }
            wtbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        ex3 ex3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout ni5Var = new ni5(context, 0, 0, false);
                    ImageView k = bh4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    ni5Var.setTag(2131296587, k);
                    if (kh6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    ni5Var.addView(k, k1f.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new h8(this, ni5Var, (byte) 2));
                    lxb.s(k, nwb.b9, null, PorterDuff.Mode.MULTIPLY);
                    ex3Var = ni5Var;
                } else {
                    fx3 fx3Var = this.f;
                    ex3 ex3Var2 = new ex3(fx3Var, context);
                    fx3Var.f = ex3Var2;
                    ex3Var = ex3Var2;
                }
            } else {
                FrameLayout gtbVar = new gtb(context);
                lxb.h(nwb.d6, null, gtbVar);
                ex3Var = gtbVar;
            }
        } else {
            FrameLayout wtbVar = new wtb(context);
            lxb.Z(wtbVar, context, 2131231236, nwb.b7);
            ex3Var = wtbVar;
        }
        return new ig9(ex3Var);
    }

    @Override
    public final void y(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        lxb.h(nwb.d6, null, ig9Var.a);
    }
}
