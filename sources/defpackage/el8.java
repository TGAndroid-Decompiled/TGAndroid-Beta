package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class el8 extends FrameLayout {
    public final gn a;
    public final TextView b;
    public final yh2 c;
    public final gl8 d;

    public el8(gl8 gl8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = gl8Var;
        asb.h(brb.i5, null, this);
        gn gnVar = new gn(getContext());
        this.a = gnVar;
        gnVar.setTextSize(1, 14.0f);
        gnVar.setTypeface(hm.o());
        int i7 = brb.f7;
        asb.X(gnVar, i7, null);
        gnVar.setSingleLine(true);
        gnVar.setEllipsize(TextUtils.TruncateAt.END);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        gnVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        asb.X(textView, i7, null);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        yh2 yh2Var = new yh2(this, getContext(), (byte) 3);
        this.c = yh2Var;
        yh2Var.setTextSize(hm.L(14.0f));
        asb.U(yh2Var, i7, null);
        if (nd6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        yh2Var.setGravity(i3);
        yh2Var.setOnClickListener(new b97(this, (byte) 25));
        boolean z = nd6.a0;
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
        addView(gnVar, dve.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (nd6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, dve.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(yh2Var, dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        gn gnVar = this.a;
        if (arrayList != null) {
            op7.i(gnVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            iu6.h(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = uw3.m(spannableStringBuilder2, gnVar.getPaint().getFontMetricsInt(), false, null, 0);
            s67.A5(m, arrayList, gnVar.getPaint().getFontMetricsInt(), false);
            gnVar.setText(m);
        } else {
            gnVar.setText(uw3.m(str, gnVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (nd6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(bq1.n(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(te4.n(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new bbc(hm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        yh2 yh2Var = this.c;
        if (i3 == 0) {
            if (this.d.s1.quiz) {
                yh2Var.c(nd6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                yh2Var.c(nd6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            yh2Var.c(nd6.M0(2131746866, null), z, true);
        } else {
            yh2Var.c(nd6.M0(2131746870, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = nd6.a0;
        TextView textView = this.b;
        gn gnVar = this.a;
        if (z2) {
            int left = gnVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = gnVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        yh2 yh2Var = this.c;
        measureChildWithMargins(yh2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = yh2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, hm.L(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(32.0f));
    }
}
