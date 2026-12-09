package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ur0 extends FrameLayout {
    public final dya a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final wr0 n;

    public ur0(wr0 wr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = wr0Var;
        this.c = keyboardButton;
        dya dyaVar = new dya(context);
        this.a = dyaVar;
        dyaVar.r = false;
        dyaVar.setTextSize(1, 14.0f);
        dyaVar.setTypeface(bm.o());
        dv7.i(dyaVar);
        addView(dyaVar, k1f.e(-2, -2, 17));
        dv7.i(dyaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new bn(keyboardButton.style.icon, dyaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(dy3.m(keyboardButton.text, dyaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        lxb.s(imageView, nwb.Pf, wr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (rpb.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, k1f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        dyaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int r1;
        int k;
        int M = bm.M(21.0f);
        int M2 = bm.M(11.0f);
        int i7 = nwb.Qf;
        iwb iwbVar = this.n.a;
        int w0 = nwb.w0(i7, iwbVar);
        int w02 = nwb.w0(nwb.Rf, iwbVar);
        int w03 = nwb.w0(nwb.Pf, iwbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                r1 = nwb.r1(0.8f, nwb.w0(nwb.Sl, iwbVar));
                k = vo2.k(nwb.w0(nwb.i6, iwbVar), r1);
            } else if (keyboardButtonStyle.bg_danger) {
                r1 = nwb.r1(0.8f, nwb.w0(nwb.Tl, iwbVar));
                k = vo2.k(nwb.w0(nwb.i6, iwbVar), r1);
            } else if (keyboardButtonStyle.bg_success) {
                r1 = nwb.r1(0.8f, nwb.w0(nwb.Ul, iwbVar));
                k = vo2.k(nwb.w0(nwb.i6, iwbVar), r1);
            }
            i = r1;
            i2 = k;
            w03 = -1;
            this.b.setColorFilter(w03);
            this.a.setTextColor(w03);
            z = this.d;
            if (!z && this.e) {
                i3 = M;
            } else {
                i3 = M2;
            }
            z2 = this.f;
            if (!z2 && this.e) {
                i4 = M;
            } else {
                i4 = M2;
            }
            if (!z2 && this.h) {
                i5 = M;
            } else {
                i5 = M2;
            }
            if (!z && this.h) {
                i6 = M;
            } else {
                i6 = M2;
            }
            setBackground(nwb.i0(i3, i4, i5, i6, i, i2, i2));
        }
        i = w0;
        i2 = w02;
        this.b.setColorFilter(w03);
        this.a.setTextColor(w03);
        z = this.d;
        if (!z) {
        }
        i3 = M2;
        z2 = this.f;
        if (!z2) {
        }
        i4 = M2;
        if (!z2) {
        }
        i5 = M2;
        if (!z) {
        }
        i6 = M2;
        setBackground(nwb.i0(i3, i4, i5, i6, i, i2, i2));
    }
}
