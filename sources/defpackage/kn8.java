package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class kn8 extends FrameLayout {
    public final fm a;
    public final TextView b;
    public final th2 c;
    public final mn8 d;

    public kn8(mn8 mn8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = mn8Var;
        cub.h(etb.i5, null, this);
        fm fmVar = new fm(getContext());
        this.a = fmVar;
        fmVar.setTextSize(1, 14.0f);
        fmVar.setTypeface(gl.o());
        int i7 = etb.f7;
        cub.X(fmVar, i7, null);
        fmVar.setSingleLine(true);
        fmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        fmVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        cub.X(textView, i7, null);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        th2 th2Var = new th2(this, getContext(), (byte) 3);
        this.c = th2Var;
        th2Var.setTextSize(gl.M(14.0f));
        cub.U(th2Var, i7, null);
        if (ue6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        th2Var.setGravity(i3);
        th2Var.setOnClickListener(new yu7(this, (byte) 23));
        boolean z = ue6.a0;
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
        addView(fmVar, vxe.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (ue6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, vxe.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(th2Var, vxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        fm fmVar = this.a;
        if (arrayList != null) {
            or7.i(fmVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            nv6.h(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = yw3.m(spannableStringBuilder2, fmVar.getPaint().getFontMetricsInt(), false, null, 0);
            z77.A5(m, arrayList, fmVar.getPaint().getFontMetricsInt(), false);
            fmVar.setText(m);
        } else {
            fmVar.setText(yw3.m(str, fmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (ue6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(pp1.n(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(nf4.o(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new edc(gl.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        th2 th2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                th2Var.c(ue6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                th2Var.c(ue6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            th2Var.c(ue6.M0(2131746885, null), z, true);
        } else {
            th2Var.c(ue6.M0(2131746889, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ue6.a0;
        TextView textView = this.b;
        fm fmVar = this.a;
        if (z2) {
            int left = fmVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = fmVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        th2 th2Var = this.c;
        measureChildWithMargins(th2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = th2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, gl.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(32.0f));
    }
}
