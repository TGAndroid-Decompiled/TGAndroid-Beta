package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nu4 extends LinearLayout {
    public final d51 a;
    public final d51 b;
    public final d51 c;
    public final long d;

    public nu4(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = qb0.a(i);
        setOrientation(1);
        de0 de0Var = new de0(context);
        de0Var.setImageDrawable(new p59(2131624319, hl.M(110.0f), hl.M(110.0f)));
        if (!hl.P1()) {
            addView(de0Var, rwe.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        vsb.X(textView, xrb.G6, null);
        textView.setGravity(1);
        textView.setText(xd6.M0(2131750436, null));
        textView.setTypeface(hl.o());
        addView(textView, rwe.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        vsb.X(textView2, xrb.c7, null);
        textView2.setGravity(1);
        if (wec.h(i).p()) {
            i2 = 2131750431;
        } else {
            i2 = 2131750432;
        }
        textView2.setText(xd6.M0(i2, null));
        textView2.setMaxWidth(hl.M(260.0f));
        textView2.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(textView2, rwe.t(-2, -2, 49, 0, 0, 0, 14));
        d51 d51Var = new d51(null, context, true);
        this.a = d51Var;
        d51Var.f();
        d51Var.i(xd6.M0(2131750435, null), false, true);
        addView(d51Var, rwe.r(-2, 44, 49));
        d51 d51Var2 = new d51(null, context, false);
        this.b = d51Var2;
        d51Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new gn2(2131232496, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) xd6.M0(2131750433, null));
        d51Var2.i(spannableStringBuilder, false, true);
        addView(d51Var2, rwe.t(-2, 44, 49, 0, 8, 0, 0));
        d51 d51Var3 = new d51(null, context, false);
        this.c = d51Var3;
        d51Var3.f();
        d51Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new hm(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) xd6.M0(2131743444, null));
        d51Var3.i(spannableStringBuilder2, false, true);
        addView(d51Var3, rwe.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hl.M(44.0f), 1073741824);
        d51 d51Var = this.a;
        d51Var.setUseWrapContent(true);
        d51 d51Var2 = this.b;
        d51Var2.setUseWrapContent(true);
        d51 d51Var3 = this.c;
        d51Var3.setUseWrapContent(true);
        d51Var.measure(makeMeasureSpec, makeMeasureSpec2);
        d51Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        d51Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        d51Var.setUseWrapContent(false);
        d51Var2.setUseWrapContent(false);
        d51Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(d51Var.getMeasuredWidth(), d51Var2.getMeasuredWidth()), d51Var3.getMeasuredWidth());
        d51Var.getLayoutParams().width = hl.M(80.0f) + max;
        d51Var2.getLayoutParams().width = hl.M(80.0f) + max;
        d51Var3.getLayoutParams().width = hl.M(80.0f) + max;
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
