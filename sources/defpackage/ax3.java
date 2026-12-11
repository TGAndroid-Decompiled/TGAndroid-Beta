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
public final class ax3 extends xe9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final dx3 f;

    public ax3(dx3 dx3Var, Context context) {
        this.f = dx3Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        dx3 dx3Var = this.f;
        if (i == dx3Var.h) {
            return 1;
        }
        if (i == dx3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        dx3 dx3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    mi5 mi5Var = (mi5) view;
                    Long l = (Long) dx3Var.e.get(i - dx3Var.n);
                    long longValue = l.longValue();
                    if (fi3.D(longValue)) {
                        TLRPC.User X1 = dx3Var.getMessagesController().X1(l);
                        if (i == dx3Var.r - 1) {
                            z = false;
                        }
                        mi5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = dx3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == dx3Var.r - 1) {
                        z = false;
                    }
                    mi5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            btb btbVar = (btb) view;
            btbVar.g(-1, jwb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232585);
                this.e = context.getResources().getDrawable(2131232586);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = jwb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.x(btbVar, drawable, i3, null, mode);
            hxb.x(btbVar, drawable2, jwb.k7, null, mode);
            zo2 zo2Var = new zo2(drawable, drawable2);
            String M02 = jh6.M0(2131745318, null);
            if (dx3Var.n == -1) {
                z = false;
            }
            btbVar.p(M02, zo2Var, z);
            btbVar.getImageView().setPadding(0, am.M(7.0f), 0, 0);
            return;
        }
        rtb rtbVar = (rtb) view;
        if (i == dx3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = dx3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) jh6.M0(2131751171, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) jh6.M0(2131751170, null));
            }
            if (uma.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) am.V2(jh6.M0(2131742348, null)));
            }
            rtbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        cx3 cx3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout mi5Var = new mi5(context, 0, 0, false);
                    ImageView k = ah4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    mi5Var.setTag(2131296587, k);
                    if (jh6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    mi5Var.addView(k, b1f.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new h8(this, mi5Var, (byte) 2));
                    hxb.s(k, jwb.b9, null, PorterDuff.Mode.MULTIPLY);
                    cx3Var = mi5Var;
                } else {
                    dx3 dx3Var = this.f;
                    cx3 cx3Var2 = new cx3(dx3Var, context);
                    dx3Var.f = cx3Var2;
                    cx3Var = cx3Var2;
                }
            } else {
                FrameLayout btbVar = new btb(context);
                hxb.h(jwb.d6, null, btbVar);
                cx3Var = btbVar;
            }
        } else {
            FrameLayout rtbVar = new rtb(context);
            hxb.Z(rtbVar, context, 2131231236, jwb.b7);
            cx3Var = rtbVar;
        }
        return new zf9(cx3Var);
    }

    @Override
    public final void y(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        hxb.h(jwb.d6, null, zf9Var.a);
    }
}
