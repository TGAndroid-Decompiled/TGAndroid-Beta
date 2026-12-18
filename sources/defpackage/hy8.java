package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class hy8 extends FrameLayout {
    public final bn a;
    public final TextView b;
    public final ek2 c;
    public final jy8 d;

    public hy8(jy8 jy8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = jy8Var;
        m7c.h(j6c.c5, null, this);
        bn bnVar = new bn(getContext());
        this.a = bnVar;
        bnVar.setTextSize(1, 14.0f);
        bnVar.setTypeface(cm.o());
        int i7 = j6c.Z6;
        m7c.X(bnVar, i7, null);
        bnVar.setSingleLine(true);
        bnVar.setEllipsize(TextUtils.TruncateAt.END);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        bnVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        m7c.X(textView, i7, null);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        ek2 ek2Var = new ek2(this, getContext(), (byte) 3);
        this.c = ek2Var;
        ek2Var.setTextSize(cm.M(14.0f));
        m7c.U(ek2Var, i7, null);
        if (on6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ek2Var.setGravity(i3);
        ek2Var.setOnClickListener(new k67(this, (byte) 28));
        boolean z = on6.a0;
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
        addView(bnVar, zdf.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (on6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, zdf.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(ek2Var, zdf.d(-2, -1.0f, (on6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        bn bnVar = this.a;
        if (arrayList != null) {
            v18.i(bnVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            l47.h(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = m14.m(spannableStringBuilder2, bnVar.getPaint().getFontMetricsInt(), false, null, 0);
            ug7.H5(m, arrayList, bnVar.getPaint().getFontMetricsInt(), false);
            bnVar.setText(m);
        } else {
            bnVar.setText(m14.m(str, bnVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (on6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(fr1.o(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(nk4.p(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new wqc(cm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        ek2 ek2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                ek2Var.c(on6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                ek2Var.c(on6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            ek2Var.c(on6.M0(2131746777, null), z, true);
        } else {
            ek2Var.c(on6.M0(2131746781, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = on6.a0;
        TextView textView = this.b;
        bn bnVar = this.a;
        if (z2) {
            int left = bnVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = bnVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        ek2 ek2Var = this.c;
        measureChildWithMargins(ek2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = ek2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, cm.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(32.0f));
    }
}
