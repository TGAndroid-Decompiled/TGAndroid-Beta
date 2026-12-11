package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class kq8 extends FrameLayout {
    public final zm a;
    public final TextView b;
    public final pi2 c;
    public final mq8 d;

    public kq8(mq8 mq8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = mq8Var;
        hxb.h(jwb.i5, null, this);
        zm zmVar = new zm(getContext());
        this.a = zmVar;
        zmVar.setTextSize(1, 14.0f);
        zmVar.setTypeface(am.o());
        int i7 = jwb.f7;
        hxb.X(zmVar, i7, null);
        zmVar.setSingleLine(true);
        zmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        zmVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        hxb.X(textView, i7, null);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        pi2 pi2Var = new pi2(this, getContext(), (byte) 3);
        this.c = pi2Var;
        pi2Var.setTextSize(am.M(14.0f));
        hxb.U(pi2Var, i7, null);
        if (jh6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        pi2Var.setGravity(i3);
        pi2Var.setOnClickListener(new fb7(this, (byte) 27));
        boolean z = jh6.a0;
        if (z) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i8 = i4 | 48;
        if (z) {
            i5 = 0;
        } else {
            i5 = 16;
        }
        addView(zmVar, b1f.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (jh6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, b1f.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(pi2Var, b1f.d(-2, -1.0f, (jh6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        zm zmVar = this.a;
        if (arrayList != null) {
            ru7.i(zmVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            rx6.h(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = ay3.m(spannableStringBuilder2, zmVar.getPaint().getFontMetricsInt(), false, null, 0);
            ca7.D5(m, arrayList, zmVar.getPaint().getFontMetricsInt(), false);
            zmVar.setText(m);
        } else {
            zmVar.setText(ay3.m(str, zmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (jh6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(kq1.p(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(ah4.n(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new dgc(am.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        pi2 pi2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                pi2Var.c(jh6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                pi2Var.c(jh6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            pi2Var.c(jh6.M0(2131746829, null), z, true);
        } else {
            pi2Var.c(jh6.M0(2131746833, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = jh6.a0;
        TextView textView = this.b;
        zm zmVar = this.a;
        if (z2) {
            int left = zmVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = zmVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(am.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        pi2 pi2Var = this.c;
        measureChildWithMargins(pi2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = pi2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, am.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(32.0f));
    }
}
