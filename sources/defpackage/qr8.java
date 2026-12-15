package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class qr8 extends FrameLayout {
    public final an a;
    public final TextView b;
    public final bj2 c;
    public final sr8 d;

    public qr8(sr8 sr8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = sr8Var;
        izb.h(gyb.c5, null, this);
        an anVar = new an(getContext());
        this.a = anVar;
        anVar.setTextSize(1, 14.0f);
        anVar.setTypeface(bm.o());
        int i7 = gyb.Z6;
        izb.X(anVar, i7, null);
        anVar.setSingleLine(true);
        anVar.setEllipsize(TextUtils.TruncateAt.END);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        anVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        izb.X(textView, i7, null);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        bj2 bj2Var = new bj2(this, getContext(), (byte) 3);
        this.c = bj2Var;
        bj2Var.setTextSize(bm.M(14.0f));
        izb.U(bj2Var, i7, null);
        if (ki6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        bj2Var.setGravity(i3);
        bj2Var.setOnClickListener(new gc7(this, (byte) 27));
        boolean z = ki6.a0;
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
        addView(anVar, l3f.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (ki6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, l3f.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(bj2Var, l3f.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        an anVar = this.a;
        if (arrayList != null) {
            uv7.i(anVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            sy6.h(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = ry3.m(spannableStringBuilder2, anVar.getPaint().getFontMetricsInt(), false, null, 0);
            db7.E5(m, arrayList, anVar.getPaint().getFontMetricsInt(), false);
            anVar.setText(m);
        } else {
            anVar.setText(ry3.m(str, anVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (ki6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(ds1.q(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(jo4.n(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new hic(bm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        bj2 bj2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                bj2Var.c(ki6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                bj2Var.c(ki6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            bj2Var.c(ki6.M0(2131746813, null), z, true);
        } else {
            bj2Var.c(ki6.M0(2131746817, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ki6.a0;
        TextView textView = this.b;
        an anVar = this.a;
        if (z2) {
            int left = anVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = anVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        bj2 bj2Var = this.c;
        measureChildWithMargins(bj2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = bj2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, bm.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(32.0f));
    }
}
