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
public final class n9b extends FrameLayout {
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
    public final rtb w;

    public n9b(Context context, boolean z, boolean z2, rtb rtbVar, boolean z3) {
        super(context);
        qub M;
        float f;
        float f2;
        ViewGroup.LayoutParams d;
        qub M2;
        int p1;
        int i;
        qub K;
        qub K2;
        qub M3;
        ViewGroup.LayoutParams d2;
        qub M4;
        float f3;
        ViewGroup.LayoutParams d3;
        float f4;
        float f5;
        float f6;
        this.w = rtbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        TextView textView = new TextView(context);
        this.a = textView;
        if (z3) {
            M = uub.g(wtb.Nl, 153);
        } else {
            M = uub.M(wtb.Lf);
        }
        uub.Y(textView, M, rtbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ol.o());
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
            d = sye.i(-2.0f, -2.0f, 8388659, f5, 5.0f, f6, 0.0f);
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
            d = sye.d(-2, -2.0f, 51, f, 5.0f, f2, 0.0f);
        }
        addView(linearLayout, d);
        TextView m = np8.m(linearLayout, textView, sye.p(-2, -2, 1.0f, 16), context);
        this.c = m;
        if (z3) {
            M2 = uub.g(wtb.Nl, 153);
        } else {
            M2 = uub.M(wtb.Lf);
        }
        uub.Y(m, M2, rtbVar);
        m.setTextSize(1, 11.0f);
        m.setTypeface(ol.o());
        m.setEllipsize(truncateAt);
        m.setPadding(ol.M(6.0f), 0, ol.M(6.33f), 0);
        int M5 = ol.M(9.0f);
        if (z3) {
            int i2 = wtb.Nl;
            i = lo2.o(wtb.v0(i2, rtbVar), 12);
            p1 = lo2.o(wtb.v0(i2, rtbVar), 20);
        } else {
            int i3 = wtb.Lf;
            int p12 = wtb.p1(0.1f, wtb.v0(i3, rtbVar));
            p1 = wtb.p1(0.24f, wtb.v0(i3, rtbVar));
            i = p12;
        }
        eg0 i0 = wtb.i0(M5, M5, M5, M5, i, p1, p1);
        if (z3) {
            int i4 = wtb.Nl;
            K = uub.g(i4, 12);
            K2 = uub.g(i4, 20);
        } else {
            int i5 = wtb.Lf;
            K = uub.K(0.1f, i5);
            K2 = uub.K(0.24f, i5);
        }
        m.setBackground(i0);
        uub.j(m, i0, K, K2, rtbVar);
        m.setGravity(17);
        m.setSingleLine(true);
        d5f.a(m);
        linearLayout.addView(m, sye.q(-2, -2, 0.0f, 16, 5, 1, 0, 0));
        m.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.b = textView2;
        if (z3) {
            M3 = uub.g(wtb.Nl, 153);
        } else {
            M3 = uub.M(wtb.Lf);
        }
        uub.Y(textView2, M3, rtbVar);
        textView2.setTextSize(1, 12.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setVisibility(4);
        if (z2) {
            d2 = sye.i(-2.0f, -2.0f, 8388661, 12.0f, 6.0f, 17.0f, 0.0f);
        } else {
            d2 = sye.d(-2, -2.0f, 53, 12.0f, 6.0f, 17.0f, 0.0f);
        }
        addView(textView2, d2);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z3) {
            M4 = uub.g(wtb.Nl, 153);
        } else {
            M4 = uub.M(wtb.Nf);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        int i6 = M4.a;
        int i7 = M4.b;
        byte b = M4.c;
        float f7 = M4.d;
        int P = uub.P(i6, i7, b, f7, rtbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        uub.N(imageView, 5, i6, i7, b, f7, rtbVar, P, porterDuffColorFilter).h = mode;
        int i8 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i8, rtbVar), 3, -1);
        qub M6 = uub.M(i8);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M6, rtbVar);
        if (z2) {
            if (z) {
                f4 = 0.0f;
            } else {
                f4 = 10.0f;
            }
            d3 = sye.i(24.0f, 24.0f, 8388661, 0.0f, 0.0f, f4, 0.0f);
        } else {
            if (z) {
                f3 = 0.0f;
            } else {
                f3 = 10.0f;
            }
            d3 = sye.d(24, 24.0f, 53, 0.0f, 0.0f, f3, 0.0f);
        }
        imageView.setTranslationY(ol.M(4.0f));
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
                textView.setText(sx3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
                zq4 zq4Var = new zq4(wtb.Mf, this.w);
                int i = this.h;
                spannableStringBuilder.setSpan(zq4Var, i, this.n + i, 33);
            } catch (Exception unused) {
            }
            TextView textView = this.a;
            textView.setText(sx3.m(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public final void e() {
        rtb rtbVar = this.w;
        if (this.r != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r);
            try {
                spannableStringBuilder.setSpan(new m9b(wtb.Mf, rtbVar), 0, this.s, 33);
                spannableStringBuilder.setSpan(new m9b(wtb.Lf, rtbVar), this.s, this.r.length(), 33);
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
            i2 = cn9.w(16.0f, this.a.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 1073741825);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(27.0f), 1073741824));
        }
    }

    public void setEdit(View.OnClickListener onClickListener) {
        TextView textView = this.c;
        textView.setVisibility(0);
        textView.setText(of6.M0(2131751214, null));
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
