package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_keyboard;
public final class pr0 extends FrameLayout {
    public final hxa a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final rr0 n;

    public pr0(rr0 rr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = rr0Var;
        this.c = keyboardButton;
        hxa hxaVar = new hxa(context);
        this.a = hxaVar;
        hxaVar.r = false;
        hxaVar.setTextSize(1, 14.0f);
        hxaVar.setTypeface(ul.o());
        yt7.i(hxaVar);
        addView(hxaVar, n0f.e(-2, -2, 17));
        yt7.i(hxaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new um(keyboardButton.style.icon, hxaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(yx3.m(keyboardButton.text, hxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        qwb.s(imageView, svb.Pf, rr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (vob.b(keyboardButton)) {
            imageView.setImageResource(2131230902);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, n0f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        hxaVar.setText(spannableStringBuilder);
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
        int M = ul.M(21.0f);
        int M2 = ul.M(11.0f);
        int i7 = svb.Qf;
        nvb nvbVar = this.n.a;
        int w0 = svb.w0(i7, nvbVar);
        int w02 = svb.w0(svb.Rf, nvbVar);
        int w03 = svb.w0(svb.Pf, nvbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                r1 = svb.r1(0.8f, svb.w0(svb.Sl, nvbVar));
                k = qo2.k(svb.w0(svb.i6, nvbVar), r1);
            } else if (keyboardButtonStyle.bg_danger) {
                r1 = svb.r1(0.8f, svb.w0(svb.Tl, nvbVar));
                k = qo2.k(svb.w0(svb.i6, nvbVar), r1);
            } else if (keyboardButtonStyle.bg_success) {
                r1 = svb.r1(0.8f, svb.w0(svb.Ul, nvbVar));
                k = qo2.k(svb.w0(svb.i6, nvbVar), r1);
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
            setBackground(svb.i0(i3, i4, i5, i6, i, i2, i2));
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
        setBackground(svb.i0(i3, i4, i5, i6, i, i2, i2));
    }
}
