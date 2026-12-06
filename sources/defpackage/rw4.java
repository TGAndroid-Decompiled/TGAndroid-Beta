package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rw4 extends LinearLayout {
    public final g61 a;
    public final g61 b;
    public final g61 c;
    public final long d;

    public rw4(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = tc0.a(i);
        setOrientation(1);
        gf0 gf0Var = new gf0(context);
        gf0Var.setImageDrawable(new d99(2131624320, ul.M(110.0f), ul.M(110.0f)));
        if (!ul.Q1()) {
            addView(gf0Var, n0f.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        qwb.X(textView, svb.G6, null);
        textView.setGravity(1);
        textView.setText(fg6.M0(2131750437, null));
        textView.setTypeface(ul.o());
        addView(textView, n0f.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, svb.c7, null);
        textView2.setGravity(1);
        if (uic.h(i).p()) {
            i2 = 2131750432;
        } else {
            i2 = 2131750433;
        }
        textView2.setText(fg6.M0(i2, null));
        textView2.setMaxWidth(ul.M(260.0f));
        textView2.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView2, n0f.t(-2, -2, 49, 0, 0, 0, 14));
        g61 g61Var = new g61(null, context, true);
        this.a = g61Var;
        g61Var.f();
        g61Var.i(fg6.M0(2131750436, null), false, true);
        addView(g61Var, n0f.r(-2, 44, 49));
        g61 g61Var2 = new g61(null, context, false);
        this.b = g61Var2;
        g61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new ro2(2131232501, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fg6.M0(2131750434, null));
        g61Var2.i(spannableStringBuilder, false, true);
        addView(g61Var2, n0f.t(-2, 44, 49, 0, 8, 0, 0));
        g61 g61Var3 = new g61(null, context, false);
        this.c = g61Var3;
        g61Var3.f();
        g61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new um(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) fg6.M0(2131743394, null));
        g61Var3.i(spannableStringBuilder2, false, true);
        addView(g61Var3, n0f.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ul.M(44.0f), 1073741824);
        g61 g61Var = this.a;
        g61Var.setUseWrapContent(true);
        g61 g61Var2 = this.b;
        g61Var2.setUseWrapContent(true);
        g61 g61Var3 = this.c;
        g61Var3.setUseWrapContent(true);
        g61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        g61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        g61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        g61Var.setUseWrapContent(false);
        g61Var2.setUseWrapContent(false);
        g61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(g61Var.getMeasuredWidth(), g61Var2.getMeasuredWidth()), g61Var3.getMeasuredWidth());
        g61Var.getLayoutParams().width = ul.M(80.0f) + max;
        g61Var2.getLayoutParams().width = ul.M(80.0f) + max;
        g61Var3.getLayoutParams().width = ul.M(80.0f) + max;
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
