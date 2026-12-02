package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dw4 extends LinearLayout {
    public final a61 a;
    public final a61 b;
    public final a61 c;
    public final long d;

    public dw4(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = nc0.a(i);
        setOrientation(1);
        af0 af0Var = new af0(context);
        af0Var.setImageDrawable(new l79(2131624319, ol.M(110.0f), ol.M(110.0f)));
        if (!ol.P1()) {
            addView(af0Var, tye.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        vub.X(textView, xtb.G6, null);
        textView.setGravity(1);
        textView.setText(pf6.M0(2131750436, null));
        textView.setTypeface(ol.o());
        addView(textView, tye.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        vub.X(textView2, xtb.c7, null);
        textView2.setGravity(1);
        if (ygc.h(i).p()) {
            i2 = 2131750431;
        } else {
            i2 = 2131750432;
        }
        textView2.setText(pf6.M0(i2, null));
        textView2.setMaxWidth(ol.M(260.0f));
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView2, tye.t(-2, -2, 49, 0, 0, 0, 14));
        a61 a61Var = new a61(null, context, true);
        this.a = a61Var;
        a61Var.f();
        a61Var.i(pf6.M0(2131750435, null), false, true);
        addView(a61Var, tye.r(-2, 44, 49));
        a61 a61Var2 = new a61(null, context, false);
        this.b = a61Var2;
        a61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new mo2(2131232497, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) pf6.M0(2131750433, null));
        a61Var2.i(spannableStringBuilder, false, true);
        addView(a61Var2, tye.t(-2, 44, 49, 0, 8, 0, 0));
        a61 a61Var3 = new a61(null, context, false);
        this.c = a61Var3;
        a61Var3.f();
        a61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new om(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) pf6.M0(2131743438, null));
        a61Var3.i(spannableStringBuilder2, false, true);
        addView(a61Var3, tye.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ol.M(44.0f), 1073741824);
        a61 a61Var = this.a;
        a61Var.setUseWrapContent(true);
        a61 a61Var2 = this.b;
        a61Var2.setUseWrapContent(true);
        a61 a61Var3 = this.c;
        a61Var3.setUseWrapContent(true);
        a61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        a61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        a61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        a61Var.setUseWrapContent(false);
        a61Var2.setUseWrapContent(false);
        a61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(a61Var.getMeasuredWidth(), a61Var2.getMeasuredWidth()), a61Var3.getMeasuredWidth());
        a61Var.getLayoutParams().width = ol.M(80.0f) + max;
        a61Var2.getLayoutParams().width = ol.M(80.0f) + max;
        a61Var3.getLayoutParams().width = ol.M(80.0f) + max;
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
