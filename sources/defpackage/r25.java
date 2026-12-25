package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r25 extends LinearLayout {
    public final d81 a;
    public final d81 b;
    public final d81 c;
    public final long d;

    public r25(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = ke0.a(i);
        setOrientation(1);
        yg0 yg0Var = new yg0(context);
        yg0Var.setImageDrawable(new vi9(2131624334, cn.M(110.0f), cn.M(110.0f)));
        if (!cn.S1()) {
            addView(yg0Var, eff.r(110, 110, 49));
        }
        TextView k = hd9.k(context, 1, 20.0f);
        f8c.X(k, d7c.A6, null);
        k.setGravity(1);
        k.setText(uo6.M0(2131750363, null));
        k.setTypeface(cn.o());
        addView(k, eff.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, d7c.W6, null);
        textView.setGravity(1);
        if (yuc.h(i).p()) {
            i2 = 2131750358;
        } else {
            i2 = 2131750359;
        }
        textView.setText(uo6.M0(i2, null));
        textView.setMaxWidth(cn.M(260.0f));
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView, eff.t(-2, -2, 49, 0, 0, 0, 14));
        d81 d81Var = new d81(null, context, true);
        this.a = d81Var;
        d81Var.f();
        d81Var.i(uo6.M0(2131750362, null), false, true);
        addView(d81Var, eff.r(-2, 44, 49));
        d81 d81Var2 = new d81(null, context, false);
        this.b = d81Var2;
        d81Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new nr2(2131232508, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) uo6.M0(2131750360, null));
        d81Var2.i(spannableStringBuilder, false, true);
        addView(d81Var2, eff.t(-2, 44, 49, 0, 8, 0, 0));
        d81 d81Var3 = new d81(null, context, false);
        this.c = d81Var3;
        d81Var3.f();
        d81Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new co(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) uo6.M0(2131743246, null));
        d81Var3.i(spannableStringBuilder2, false, true);
        addView(d81Var3, eff.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), 1073741824);
        d81 d81Var = this.a;
        d81Var.setUseWrapContent(true);
        d81 d81Var2 = this.b;
        d81Var2.setUseWrapContent(true);
        d81 d81Var3 = this.c;
        d81Var3.setUseWrapContent(true);
        d81Var.measure(makeMeasureSpec, makeMeasureSpec2);
        d81Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        d81Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        d81Var.setUseWrapContent(false);
        d81Var2.setUseWrapContent(false);
        d81Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(d81Var.getMeasuredWidth(), d81Var2.getMeasuredWidth()), d81Var3.getMeasuredWidth());
        d81Var.getLayoutParams().width = cn.M(80.0f) + max;
        d81Var2.getLayoutParams().width = cn.M(80.0f) + max;
        d81Var3.getLayoutParams().width = cn.M(80.0f) + max;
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
