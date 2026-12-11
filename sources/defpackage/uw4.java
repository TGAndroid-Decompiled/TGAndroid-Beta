package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uw4 extends LinearLayout {
    public final l61 a;
    public final l61 b;
    public final l61 c;
    public final long d;

    public uw4(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = yc0.a(i);
        setOrientation(1);
        lf0 lf0Var = new lf0(context);
        lf0Var.setImageDrawable(new z99(2131624320, am.M(110.0f), am.M(110.0f)));
        if (!am.R1()) {
            addView(lf0Var, b1f.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        hxb.X(textView, jwb.G6, null);
        textView.setGravity(1);
        textView.setText(jh6.M0(2131750438, null));
        textView.setTypeface(am.o());
        addView(textView, b1f.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        hxb.X(textView2, jwb.c7, null);
        textView2.setGravity(1);
        if (djc.h(i).p()) {
            i2 = 2131750433;
        } else {
            i2 = 2131750434;
        }
        textView2.setText(jh6.M0(i2, null));
        textView2.setMaxWidth(am.M(260.0f));
        textView2.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView2, b1f.t(-2, -2, 49, 0, 0, 0, 14));
        l61 l61Var = new l61(null, context, true);
        this.a = l61Var;
        l61Var.f();
        l61Var.i(jh6.M0(2131750437, null), false, true);
        addView(l61Var, b1f.r(-2, 44, 49));
        l61 l61Var2 = new l61(null, context, false);
        this.b = l61Var2;
        l61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new wo2(2131232503, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) jh6.M0(2131750435, null));
        l61Var2.i(spannableStringBuilder, false, true);
        addView(l61Var2, b1f.t(-2, 44, 49, 0, 8, 0, 0));
        l61 l61Var3 = new l61(null, context, false);
        this.c = l61Var3;
        l61Var3.f();
        l61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new an(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) jh6.M0(2131743371, null));
        l61Var3.i(spannableStringBuilder2, false, true);
        addView(l61Var3, b1f.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(am.M(44.0f), 1073741824);
        l61 l61Var = this.a;
        l61Var.setUseWrapContent(true);
        l61 l61Var2 = this.b;
        l61Var2.setUseWrapContent(true);
        l61 l61Var3 = this.c;
        l61Var3.setUseWrapContent(true);
        l61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        l61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        l61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        l61Var.setUseWrapContent(false);
        l61Var2.setUseWrapContent(false);
        l61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(l61Var.getMeasuredWidth(), l61Var2.getMeasuredWidth()), l61Var3.getMeasuredWidth());
        l61Var.getLayoutParams().width = am.M(80.0f) + max;
        l61Var2.getLayoutParams().width = am.M(80.0f) + max;
        l61Var3.getLayoutParams().width = am.M(80.0f) + max;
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
