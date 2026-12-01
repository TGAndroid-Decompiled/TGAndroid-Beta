package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kv4 extends LinearLayout {
    public final o51 a;
    public final o51 b;
    public final o51 c;
    public final long d;

    public kv4(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = ac0.a(i);
        setOrientation(1);
        ne0 ne0Var = new ne0(context);
        ne0Var.setImageDrawable(new r69(2131624319, gl.M(110.0f), gl.M(110.0f)));
        if (!gl.P1()) {
            addView(ne0Var, uxe.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        aub.X(textView, ctb.G6, null);
        textView.setGravity(1);
        textView.setText(ve6.M0(2131750436, null));
        textView.setTypeface(gl.o());
        addView(textView, uxe.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        aub.X(textView2, ctb.c7, null);
        textView2.setGravity(1);
        if (bgc.h(i).p()) {
            i2 = 2131750431;
        } else {
            i2 = 2131750432;
        }
        textView2.setText(ve6.M0(i2, null));
        textView2.setMaxWidth(gl.M(260.0f));
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, uxe.t(-2, -2, 49, 0, 0, 0, 14));
        o51 o51Var = new o51(null, context, true);
        this.a = o51Var;
        o51Var.f();
        o51Var.i(ve6.M0(2131750435, null), false, true);
        addView(o51Var, uxe.r(-2, 44, 49));
        o51 o51Var2 = new o51(null, context, false);
        this.b = o51Var2;
        o51Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new zn2(2131232496, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ve6.M0(2131750433, null));
        o51Var2.i(spannableStringBuilder, false, true);
        addView(o51Var2, uxe.t(-2, 44, 49, 0, 8, 0, 0));
        o51 o51Var3 = new o51(null, context, false);
        this.c = o51Var3;
        o51Var3.f();
        o51Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new gm(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) ve6.M0(2131743444, null));
        o51Var3.i(spannableStringBuilder2, false, true);
        addView(o51Var3, uxe.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), 1073741824);
        o51 o51Var = this.a;
        o51Var.setUseWrapContent(true);
        o51 o51Var2 = this.b;
        o51Var2.setUseWrapContent(true);
        o51 o51Var3 = this.c;
        o51Var3.setUseWrapContent(true);
        o51Var.measure(makeMeasureSpec, makeMeasureSpec2);
        o51Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        o51Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        o51Var.setUseWrapContent(false);
        o51Var2.setUseWrapContent(false);
        o51Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(o51Var.getMeasuredWidth(), o51Var2.getMeasuredWidth()), o51Var3.getMeasuredWidth());
        o51Var.getLayoutParams().width = gl.M(80.0f) + max;
        o51Var2.getLayoutParams().width = gl.M(80.0f) + max;
        o51Var3.getLayoutParams().width = gl.M(80.0f) + max;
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
