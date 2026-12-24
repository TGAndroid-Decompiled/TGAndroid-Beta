package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class t25 extends LinearLayout {
    public final f81 a;
    public final f81 b;
    public final f81 c;
    public final long d;

    public t25(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = ke0.a(i);
        setOrientation(1);
        yg0 yg0Var = new yg0(context);
        yg0Var.setImageDrawable(new vj9(2131624334, cn.M(110.0f), cn.M(110.0f)));
        if (!cn.S1()) {
            addView(yg0Var, mgf.r(110, 110, 49));
        }
        TextView k = dg9.k(context, 1, 20.0f);
        n9c.X(k, l8c.A6, null);
        k.setGravity(1);
        k.setText(xo6.M0(2131750364, null));
        k.setTypeface(cn.o());
        addView(k, mgf.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, l8c.W6, null);
        textView.setGravity(1);
        if (hwc.h(i).p()) {
            i2 = 2131750359;
        } else {
            i2 = 2131750360;
        }
        textView.setText(xo6.M0(i2, null));
        textView.setMaxWidth(cn.M(260.0f));
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView, mgf.t(-2, -2, 49, 0, 0, 0, 14));
        f81 f81Var = new f81(null, context, true);
        this.a = f81Var;
        f81Var.f();
        f81Var.i(xo6.M0(2131750363, null), false, true);
        addView(f81Var, mgf.r(-2, 44, 49));
        f81 f81Var2 = new f81(null, context, false);
        this.b = f81Var2;
        f81Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new pr2(2131232508, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) xo6.M0(2131750361, null));
        f81Var2.i(spannableStringBuilder, false, true);
        addView(f81Var2, mgf.t(-2, 44, 49, 0, 8, 0, 0));
        f81 f81Var3 = new f81(null, context, false);
        this.c = f81Var3;
        f81Var3.f();
        f81Var3.setVisibility(8);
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
        spannableStringBuilder2.append((CharSequence) xo6.M0(2131743243, null));
        f81Var3.i(spannableStringBuilder2, false, true);
        addView(f81Var3, mgf.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), 1073741824);
        f81 f81Var = this.a;
        f81Var.setUseWrapContent(true);
        f81 f81Var2 = this.b;
        f81Var2.setUseWrapContent(true);
        f81 f81Var3 = this.c;
        f81Var3.setUseWrapContent(true);
        f81Var.measure(makeMeasureSpec, makeMeasureSpec2);
        f81Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        f81Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        f81Var.setUseWrapContent(false);
        f81Var2.setUseWrapContent(false);
        f81Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(f81Var.getMeasuredWidth(), f81Var2.getMeasuredWidth()), f81Var3.getMeasuredWidth());
        f81Var.getLayoutParams().width = cn.M(80.0f) + max;
        f81Var2.getLayoutParams().width = cn.M(80.0f) + max;
        f81Var3.getLayoutParams().width = cn.M(80.0f) + max;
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
