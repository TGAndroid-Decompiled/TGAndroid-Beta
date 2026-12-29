package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class oy4 extends LinearLayout {
    public final w61 a;
    public final w61 b;
    public final w61 c;
    public final long d;

    public oy4(Context context, int i) {
        super(context);
        int i2;
        a2c a = rd0.a(i);
        setOrientation(1);
        cg0 cg0Var = new cg0(context);
        cg0Var.setImageDrawable(new ic9(2131624334, nm.M(110.0f), nm.M(110.0f)));
        if (!nm.S1()) {
            addView(cg0Var, euh.r(110, 110, 49));
        }
        TextView k = y69.k(context, 1, 20.0f);
        ane.X(k, yle.A6, null);
        k.setGravity(1);
        k.setText(fj6.M0(2131750363, null));
        k.setTypeface(nm.o());
        addView(k, euh.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        ane.X(textView, yle.W6, null);
        textView.setGravity(1);
        if (t9f.h(i).p()) {
            i2 = 2131750358;
        } else {
            i2 = 2131750359;
        }
        textView.setText(fj6.M0(i2, null));
        textView.setMaxWidth(nm.M(260.0f));
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView, euh.t(-2, -2, 49, 0, 0, 0, 14));
        w61 w61Var = new w61(null, context, true);
        this.a = w61Var;
        w61Var.f();
        w61Var.i(fj6.M0(2131750362, null), false, true);
        addView(w61Var, euh.r(-2, 44, 49));
        w61 w61Var2 = new w61(null, context, false);
        this.b = w61Var2;
        w61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new to2(2131232508, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fj6.M0(2131750360, null));
        w61Var2.i(spannableStringBuilder, false, true);
        addView(w61Var2, euh.t(-2, 44, 49, 0, 8, 0, 0));
        w61 w61Var3 = new w61(null, context, false);
        this.c = w61Var3;
        w61Var3.f();
        w61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new nn(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) fj6.M0(2131743212, null));
        w61Var3.i(spannableStringBuilder2, false, true);
        addView(w61Var3, euh.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), 1073741824);
        w61 w61Var = this.a;
        w61Var.setUseWrapContent(true);
        w61 w61Var2 = this.b;
        w61Var2.setUseWrapContent(true);
        w61 w61Var3 = this.c;
        w61Var3.setUseWrapContent(true);
        w61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        w61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        w61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        w61Var.setUseWrapContent(false);
        w61Var2.setUseWrapContent(false);
        w61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(w61Var.getMeasuredWidth(), w61Var2.getMeasuredWidth()), w61Var3.getMeasuredWidth());
        w61Var.getLayoutParams().width = nm.M(80.0f) + max;
        w61Var2.getLayoutParams().width = nm.M(80.0f) + max;
        w61Var3.getLayoutParams().width = nm.M(80.0f) + max;
        super.onMeasure(i, i2);
    }

    public void setUseAnEmojiVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.c.setVisibility(i);
    }
}
