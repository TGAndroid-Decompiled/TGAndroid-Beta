package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class em8 extends FrameLayout {
    public final gm a;
    public final TextView b;
    public final ah2 c;
    public final gm8 d;

    public em8(gm8 gm8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = gm8Var;
        vsb.h(xrb.i5, null, this);
        gm gmVar = new gm(getContext());
        this.a = gmVar;
        gmVar.setTextSize(1, 14.0f);
        gmVar.setTypeface(hl.o());
        int i7 = xrb.f7;
        vsb.X(gmVar, i7, null);
        gmVar.setSingleLine(true);
        gmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        gmVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        vsb.X(textView, i7, null);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        ah2 ah2Var = new ah2(this, getContext(), (byte) 3);
        this.c = ah2Var;
        ah2Var.setTextSize(hl.M(14.0f));
        vsb.U(ah2Var, i7, null);
        if (xd6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ah2Var.setGravity(i3);
        ah2Var.setOnClickListener(new tt7(this, (byte) 23));
        boolean z = xd6.a0;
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
        addView(gmVar, rwe.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (xd6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, rwe.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(ah2Var, rwe.d(-2, -1.0f, (xd6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        gm gmVar = this.a;
        if (arrayList != null) {
            lq7.i(gmVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            qu6.h(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = bw3.m(spannableStringBuilder2, gmVar.getPaint().getFontMetricsInt(), false, null, 0);
            a77.A5(m, arrayList, gmVar.getPaint().getFontMetricsInt(), false);
            gmVar.setText(m);
        } else {
            gmVar.setText(bw3.m(str, gmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (xd6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(dp1.n(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(se4.o(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new xbc(hl.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        ah2 ah2Var = this.c;
        if (i3 == 0) {
            if (this.d.s1.quiz) {
                ah2Var.c(xd6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                ah2Var.c(xd6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            ah2Var.c(xd6.M0(2131746890, null), z, true);
        } else {
            ah2Var.c(xd6.M0(2131746894, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = xd6.a0;
        TextView textView = this.b;
        gm gmVar = this.a;
        if (z2) {
            int left = gmVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = gmVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        ah2 ah2Var = this.c;
        measureChildWithMargins(ah2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = ah2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, hl.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(32.0f));
    }
}
