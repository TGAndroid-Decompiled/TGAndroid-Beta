package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class hp8 extends FrameLayout {
    public final om a;
    public final TextView b;
    public final gi2 c;
    public final jp8 d;

    public hp8(jp8 jp8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = jp8Var;
        jwb.h(lvb.i5, null, this);
        om omVar = new om(getContext());
        this.a = omVar;
        omVar.setTextSize(1, 14.0f);
        omVar.setTypeface(pl.o());
        int i7 = lvb.f7;
        jwb.X(omVar, i7, null);
        omVar.setSingleLine(true);
        omVar.setEllipsize(TextUtils.TruncateAt.END);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        omVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        jwb.X(textView, i7, null);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        gi2 gi2Var = new gi2(this, getContext(), (byte) 3);
        this.c = gi2Var;
        gi2Var.setTextSize(pl.M(14.0f));
        jwb.U(gi2Var, i7, null);
        if (ag6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        gi2Var.setGravity(i3);
        gi2Var.setOnClickListener(new is7(this, (byte) 24));
        boolean z = ag6.a0;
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
        addView(omVar, j0f.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (ag6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, j0f.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(gi2Var, j0f.d(-2, -1.0f, (ag6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        om omVar = this.a;
        if (arrayList != null) {
            rt7.i(omVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            sw6.h(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = ux3.m(spannableStringBuilder2, omVar.getPaint().getFontMetricsInt(), false, null, 0);
            e97.C5(m, arrayList, omVar.getPaint().getFontMetricsInt(), false);
            omVar.setText(m);
        } else {
            omVar.setText(ux3.m(str, omVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (ag6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(cq1.o(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(tg4.o(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new ofc(pl.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        gi2 gi2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                gi2Var.c(ag6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                gi2Var.c(ag6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            gi2Var.c(ag6.M0(2131746845, null), z, true);
        } else {
            gi2Var.c(ag6.M0(2131746849, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ag6.a0;
        TextView textView = this.b;
        om omVar = this.a;
        if (z2) {
            int left = omVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = omVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        gi2 gi2Var = this.c;
        measureChildWithMargins(gi2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = gi2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, pl.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(32.0f));
    }
}
