package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p15 extends LinearLayout {
    public final f71 a;
    public final f71 b;
    public final f71 c;
    public final long d;

    public p15(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = kd0.a(i);
        setOrientation(1);
        xf0 xf0Var = new xf0(context);
        xf0Var.setImageDrawable(new bi9(2131624333, cm.M(110.0f), cm.M(110.0f)));
        if (!cm.R1()) {
            addView(xf0Var, zdf.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        m7c.X(textView, j6c.A6, null);
        textView.setGravity(1);
        textView.setText(on6.M0(2131750410, null));
        textView.setTypeface(cm.o());
        addView(textView, zdf.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.W6, null);
        textView2.setGravity(1);
        if (ztc.h(i).p()) {
            i2 = 2131750405;
        } else {
            i2 = 2131750406;
        }
        textView2.setText(on6.M0(i2, null));
        textView2.setMaxWidth(cm.M(260.0f));
        textView2.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView2, zdf.t(-2, -2, 49, 0, 0, 0, 14));
        f71 f71Var = new f71(null, context, true);
        this.a = f71Var;
        f71Var.f();
        f71Var.i(on6.M0(2131750409, null), false, true);
        addView(f71Var, zdf.r(-2, 44, 49));
        f71 f71Var2 = new f71(null, context, false);
        this.b = f71Var2;
        f71Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new mq2(2131232507, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) on6.M0(2131750407, null));
        f71Var2.i(spannableStringBuilder, false, true);
        addView(f71Var2, zdf.t(-2, 44, 49, 0, 8, 0, 0));
        f71 f71Var3 = new f71(null, context, false);
        this.c = f71Var3;
        f71Var3.f();
        f71Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new cn(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) on6.M0(2131743319, null));
        f71Var3.i(spannableStringBuilder2, false, true);
        addView(f71Var3, zdf.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cm.M(44.0f), 1073741824);
        f71 f71Var = this.a;
        f71Var.setUseWrapContent(true);
        f71 f71Var2 = this.b;
        f71Var2.setUseWrapContent(true);
        f71 f71Var3 = this.c;
        f71Var3.setUseWrapContent(true);
        f71Var.measure(makeMeasureSpec, makeMeasureSpec2);
        f71Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        f71Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        f71Var.setUseWrapContent(false);
        f71Var2.setUseWrapContent(false);
        f71Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(f71Var.getMeasuredWidth(), f71Var2.getMeasuredWidth()), f71Var3.getMeasuredWidth());
        f71Var.getLayoutParams().width = cm.M(80.0f) + max;
        f71Var2.getLayoutParams().width = cm.M(80.0f) + max;
        f71Var3.getLayoutParams().width = cm.M(80.0f) + max;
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
