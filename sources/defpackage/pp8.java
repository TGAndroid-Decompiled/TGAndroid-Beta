package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class pp8 extends FrameLayout {
    public final tm a;
    public final TextView b;
    public final li2 c;
    public final rp8 d;

    public pp8(rp8 rp8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = rp8Var;
        qwb.h(svb.i5, null, this);
        tm tmVar = new tm(getContext());
        this.a = tmVar;
        tmVar.setTextSize(1, 14.0f);
        tmVar.setTypeface(ul.o());
        int i7 = svb.f7;
        qwb.X(tmVar, i7, null);
        tmVar.setSingleLine(true);
        tmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        tmVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        qwb.X(textView, i7, null);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        li2 li2Var = new li2(this, getContext(), (byte) 3);
        this.c = li2Var;
        li2Var.setTextSize(ul.M(14.0f));
        qwb.U(li2Var, i7, null);
        if (fg6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        li2Var.setGravity(i3);
        li2Var.setOnClickListener(new os7(this, (byte) 24));
        boolean z = fg6.a0;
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
        addView(tmVar, n0f.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (fg6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, n0f.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(li2Var, n0f.d(-2, -1.0f, (fg6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        tm tmVar = this.a;
        if (arrayList != null) {
            yt7.i(tmVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            yw6.h(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = yx3.m(spannableStringBuilder2, tmVar.getPaint().getFontMetricsInt(), false, null, 0);
            k97.C5(m, arrayList, tmVar.getPaint().getFontMetricsInt(), false);
            tmVar.setText(m);
        } else {
            tmVar.setText(yx3.m(str, tmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (fg6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(iq1.p(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(xg4.n(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new vfc(ul.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        li2 li2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                li2Var.c(fg6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                li2Var.c(fg6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            li2Var.c(fg6.M0(2131746846, null), z, true);
        } else {
            li2Var.c(fg6.M0(2131746850, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = fg6.a0;
        TextView textView = this.b;
        tm tmVar = this.a;
        if (z2) {
            int left = tmVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = tmVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        li2 li2Var = this.c;
        measureChildWithMargins(li2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = li2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, ul.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(32.0f));
    }
}
