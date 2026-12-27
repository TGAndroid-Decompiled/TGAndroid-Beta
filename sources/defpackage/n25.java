package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class n25 extends LinearLayout {
    public final z71 a;
    public final z71 b;
    public final z71 c;
    public final long d;

    public n25(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = ie0.a(i);
        setOrientation(1);
        vg0 vg0Var = new vg0(context);
        vg0Var.setImageDrawable(new qj9(2131624334, an.M(110.0f), an.M(110.0f)));
        if (!an.S1()) {
            addView(vg0Var, tzg.r(110, 110, 49));
        }
        TextView k = de9.k(context, 1, 20.0f);
        qsd.X(k, ord.A6, null);
        k.setGravity(1);
        k.setText(qo6.M0(2131750363, null));
        k.setTypeface(an.o());
        addView(k, tzg.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.W6, null);
        textView.setGravity(1);
        if (mfe.h(i).p()) {
            i2 = 2131750358;
        } else {
            i2 = 2131750359;
        }
        textView.setText(qo6.M0(i2, null));
        textView.setMaxWidth(an.M(260.0f));
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView, tzg.t(-2, -2, 49, 0, 0, 0, 14));
        z71 z71Var = new z71(null, context, true);
        this.a = z71Var;
        z71Var.f();
        z71Var.i(qo6.M0(2131750362, null), false, true);
        addView(z71Var, tzg.r(-2, 44, 49));
        z71 z71Var2 = new z71(null, context, false);
        this.b = z71Var2;
        z71Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new hr2(2131232508, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qo6.M0(2131750360, null));
        z71Var2.i(spannableStringBuilder, false, true);
        addView(z71Var2, tzg.t(-2, 44, 49, 0, 8, 0, 0));
        z71 z71Var3 = new z71(null, context, false);
        this.c = z71Var3;
        z71Var3.f();
        z71Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new ao(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) qo6.M0(2131743246, null));
        z71Var3.i(spannableStringBuilder2, false, true);
        addView(z71Var3, tzg.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(an.M(44.0f), 1073741824);
        z71 z71Var = this.a;
        z71Var.setUseWrapContent(true);
        z71 z71Var2 = this.b;
        z71Var2.setUseWrapContent(true);
        z71 z71Var3 = this.c;
        z71Var3.setUseWrapContent(true);
        z71Var.measure(makeMeasureSpec, makeMeasureSpec2);
        z71Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        z71Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        z71Var.setUseWrapContent(false);
        z71Var2.setUseWrapContent(false);
        z71Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(z71Var.getMeasuredWidth(), z71Var2.getMeasuredWidth()), z71Var3.getMeasuredWidth());
        z71Var.getLayoutParams().width = an.M(80.0f) + max;
        z71Var2.getLayoutParams().width = an.M(80.0f) + max;
        z71Var3.getLayoutParams().width = an.M(80.0f) + max;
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
