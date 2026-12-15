package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jx4 extends LinearLayout {
    public final o61 a;
    public final o61 b;
    public final o61 c;
    public final long d;

    public jx4(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = zc0.a(i);
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new db9(2131624320, bm.M(110.0f), bm.M(110.0f)));
        if (!bm.R1()) {
            addView(mf0Var, h3f.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        ezb.X(textView, cyb.A6, null);
        textView.setGravity(1);
        textView.setText(hi6.M0(2131750434, null));
        textView.setTypeface(bm.o());
        addView(textView, h3f.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        ezb.X(textView2, cyb.W6, null);
        textView2.setGravity(1);
        if (dlc.h(i).p()) {
            i2 = 2131750429;
        } else {
            i2 = 2131750430;
        }
        textView2.setText(hi6.M0(i2, null));
        textView2.setMaxWidth(bm.M(260.0f));
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView2, h3f.t(-2, -2, 49, 0, 0, 0, 14));
        o61 o61Var = new o61(null, context, true);
        this.a = o61Var;
        o61Var.f();
        o61Var.i(hi6.M0(2131750433, null), false, true);
        addView(o61Var, h3f.r(-2, 44, 49));
        o61 o61Var2 = new o61(null, context, false);
        this.b = o61Var2;
        o61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new ip2(2131232503, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) hi6.M0(2131750431, null));
        o61Var2.i(spannableStringBuilder, false, true);
        addView(o61Var2, h3f.t(-2, 44, 49, 0, 8, 0, 0));
        o61 o61Var3 = new o61(null, context, false);
        this.c = o61Var3;
        o61Var3.f();
        o61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new bn(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) hi6.M0(2131743355, null));
        o61Var3.i(spannableStringBuilder2, false, true);
        addView(o61Var3, h3f.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), 1073741824);
        o61 o61Var = this.a;
        o61Var.setUseWrapContent(true);
        o61 o61Var2 = this.b;
        o61Var2.setUseWrapContent(true);
        o61 o61Var3 = this.c;
        o61Var3.setUseWrapContent(true);
        o61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        o61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        o61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        o61Var.setUseWrapContent(false);
        o61Var2.setUseWrapContent(false);
        o61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(o61Var.getMeasuredWidth(), o61Var2.getMeasuredWidth()), o61Var3.getMeasuredWidth());
        o61Var.getLayoutParams().width = bm.M(80.0f) + max;
        o61Var2.getLayoutParams().width = bm.M(80.0f) + max;
        o61Var3.getLayoutParams().width = bm.M(80.0f) + max;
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
