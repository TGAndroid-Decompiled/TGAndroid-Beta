package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class pfb extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public boolean e;
    public CharSequence f;
    public int h;
    public int n;
    public CharSequence r;
    public int s;
    public final k0c w;

    public pfb(Context context, boolean z, boolean z2, k0c k0cVar, boolean z3) {
        super(context);
        n1c M;
        float f;
        float f2;
        ViewGroup.LayoutParams d;
        n1c M2;
        int p1;
        int i;
        n1c K;
        n1c K2;
        n1c M3;
        ViewGroup.LayoutParams d2;
        n1c M4;
        float f3;
        ViewGroup.LayoutParams d3;
        float f4;
        float f5;
        float f6;
        this.w = k0cVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        if (z3) {
            M = r1c.g(p0c.Fl, 153);
        } else {
            M = r1c.M(p0c.Ff);
        }
        r1c.Y(textView, M, k0cVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            textView.setGravity(17);
            textView.setTextAlignment(4);
        }
        if (z2) {
            if (z) {
                f5 = 5.0f;
            } else {
                f5 = 15.0f;
            }
            if (z) {
                f6 = 15.0f;
            } else {
                f6 = 25.0f;
            }
            d = o6f.i(-2.0f, -2.0f, 8388659, f5, 5.0f, f6, 0.0f);
        } else {
            if (z) {
                f = 5.0f;
            } else {
                f = 15.0f;
            }
            if (z) {
                f2 = 15.0f;
            } else {
                f2 = 25.0f;
            }
            d = o6f.d(-2, -2.0f, 51, f, 5.0f, f2, 0.0f);
        }
        addView(linearLayout, d);
        TextView j = nu9.j(linearLayout, textView, o6f.p(-2, -2, 1.0f, 16), context);
        this.c = j;
        if (z3) {
            M2 = r1c.g(p0c.Fl, 153);
        } else {
            M2 = r1c.M(p0c.Ff);
        }
        r1c.Y(j, M2, k0cVar);
        j.setTextSize(1, 11.0f);
        j.setTypeface(bm.o());
        j.setEllipsize(truncateAt);
        j.setPadding(bm.M(6.0f), 0, bm.M(6.33f), 0);
        int M5 = bm.M(9.0f);
        if (z3) {
            int i2 = p0c.Fl;
            i = fp2.p(p0c.u0(i2, k0cVar), 12);
            p1 = fp2.p(p0c.u0(i2, k0cVar), 20);
        } else {
            int i3 = p0c.Ff;
            int p12 = p0c.p1(0.1f, p0c.u0(i3, k0cVar));
            p1 = p0c.p1(0.24f, p0c.u0(i3, k0cVar));
            i = p12;
        }
        tx9 h0 = p0c.h0(M5, M5, M5, M5, i, p1, p1);
        if (z3) {
            int i4 = p0c.Fl;
            K = r1c.g(i4, 12);
            K2 = r1c.g(i4, 20);
        } else {
            int i5 = p0c.Ff;
            K = r1c.K(0.1f, i5);
            K2 = r1c.K(0.24f, i5);
        }
        j.setBackground(h0);
        r1c.j(j, h0, K, K2, k0cVar);
        j.setGravity(17);
        j.setSingleLine(true);
        cdf.a(j);
        linearLayout.addView(j, o6f.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        j.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        if (z3) {
            M3 = r1c.g(p0c.Fl, 153);
        } else {
            M3 = r1c.M(p0c.Ff);
        }
        r1c.Y(textView2, M3, k0cVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        if (z2) {
            d2 = o6f.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f);
        } else {
            d2 = o6f.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f);
        }
        addView(textView2, d2);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z3) {
            M4 = r1c.g(p0c.Fl, 153);
        } else {
            M4 = r1c.M(p0c.Hf);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = M4.a;
        int i7 = M4.b;
        byte b = M4.c;
        float f7 = M4.d;
        int P = r1c.P(i6, i7, b, f7, k0cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        r1c.N(imageView, 5, i6, i7, b, f7, k0cVar, P, porterDuffColorFilter).h = mode;
        int i8 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i8, k0cVar), 3, -1);
        n1c M6 = r1c.M(i8);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M6, k0cVar);
        if (z2) {
            if (z) {
                f4 = 0.0f;
            } else {
                f4 = 10.0f;
            }
            d3 = o6f.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, f4, 0.0f);
        } else {
            if (z) {
                f3 = 0.0f;
            } else {
                f3 = 10.0f;
            }
            d3 = o6f.d(24, 24.0f, 53, 0.0f, 0.0f, f3, 0.0f);
        }
        imageView.setTranslationY(bm.M(4.0f));
        addView(imageView, d3);
    }

    public final void a(int i, CharSequence charSequence) {
        b(charSequence, i, null, 0, 0);
    }

    public final void b(CharSequence charSequence, int i, String str, int i2, int i3) {
        this.f = charSequence;
        this.h = i2;
        this.n = i3;
        TextView textView = this.a;
        ImageView imageView = this.d;
        if (charSequence == null) {
            this.e = true;
            textView.setText("");
            imageView.setVisibility(4);
        } else {
            this.e = false;
            if (i3 != 0) {
                d();
            } else {
                textView.setText(sy3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
            }
            if (i != 0) {
                imageView.setImageResource(i);
                imageView.setContentDescription(str);
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(4);
            }
        }
        this.c.setVisibility(8);
    }

    public final void c(int i, CharSequence charSequence) {
        int i2;
        this.r = charSequence;
        this.s = i;
        if (charSequence != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.b.setVisibility(i2);
        e();
    }

    public final void d() {
        if (this.f != null && this.n > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f);
            try {
                fs4 fs4Var = new fs4(p0c.Gf, this.w);
                int i = this.h;
                spannableStringBuilder.setSpan(fs4Var, i, this.n + i, 33);
            } catch (Exception unused) {
            }
            TextView textView = this.a;
            textView.setText(sy3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public final void e() {
        k0c k0cVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new ofb(p0c.Gf, k0cVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new ofb(p0c.Ff, k0cVar), this.s, this.r.length(), 33);
            } catch (Exception unused) {
            }
            this.b.setText(spannableStringBuilder);
        }
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void invalidate() {
        this.a.invalidate();
        super.invalidate();
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view == this.b) {
            i2 = nu9.w(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(27.0f), 1073741824));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(wi6.M0(2131751213, null));
        textView.setOnClickListener(onClickListener);
    }

    public void setHeaderOnClick(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }

    public void setOnIconClickListener(View.OnClickListener onClickListener) {
        this.d.setOnClickListener(onClickListener);
    }

    public void setTitleColor(int i) {
        this.a.setTextColor(i);
    }
}
