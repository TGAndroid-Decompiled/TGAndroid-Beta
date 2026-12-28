package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class ny4 extends LinearLayout {
    public final v61 a;
    public final v61 b;
    public final v61 c;
    public final long d;

    public ny4(Context context, int i) {
        super(context);
        int i2;
        jzb a = rd0.a(i);
        setOrientation(1);
        cg0 cg0Var = new cg0(context);
        cg0Var.setImageDrawable(new pa9(2131624334, nm.M(110.0f), nm.M(110.0f)));
        if (!nm.S1()) {
            addView(cg0Var, nqh.r(110, 110, 49));
        }
        TextView k = g59.k(context, 1, 20.0f);
        cke.X(k, aje.A6, null);
        k.setGravity(1);
        k.setText(ki6.M0(2131750363, null));
        k.setTypeface(nm.o());
        addView(k, nqh.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        cke.X(textView, aje.W6, null);
        textView.setGravity(1);
        if (b6f.h(i).p()) {
            i2 = 2131750358;
        } else {
            i2 = 2131750359;
        }
        textView.setText(ki6.M0(i2, null));
        textView.setMaxWidth(nm.M(260.0f));
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView, nqh.t(-2, -2, 49, 0, 0, 0, 14));
        v61 v61Var = new v61(null, context, true);
        this.a = v61Var;
        v61Var.f();
        v61Var.i(ki6.M0(2131750362, null), false, true);
        addView(v61Var, nqh.r(-2, 44, 49));
        v61 v61Var2 = new v61(null, context, false);
        this.b = v61Var2;
        v61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new so2(2131232508, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131750360, null));
        v61Var2.i(spannableStringBuilder, false, true);
        addView(v61Var2, nqh.t(-2, 44, 49, 0, 8, 0, 0));
        v61 v61Var3 = new v61(null, context, false);
        this.c = v61Var3;
        v61Var3.f();
        v61Var3.setVisibility(8);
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
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131743246, null));
        v61Var3.i(spannableStringBuilder2, false, true);
        addView(v61Var3, nqh.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), 1073741824);
        v61 v61Var = this.a;
        v61Var.setUseWrapContent(true);
        v61 v61Var2 = this.b;
        v61Var2.setUseWrapContent(true);
        v61 v61Var3 = this.c;
        v61Var3.setUseWrapContent(true);
        v61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        v61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        v61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        v61Var.setUseWrapContent(false);
        v61Var2.setUseWrapContent(false);
        v61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(v61Var.getMeasuredWidth(), v61Var2.getMeasuredWidth()), v61Var3.getMeasuredWidth());
        v61Var.getLayoutParams().width = nm.M(80.0f) + max;
        v61Var2.getLayoutParams().width = nm.M(80.0f) + max;
        v61Var3.getLayoutParams().width = nm.M(80.0f) + max;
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
