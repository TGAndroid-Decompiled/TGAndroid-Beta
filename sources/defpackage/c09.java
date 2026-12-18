package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class c09 extends FrameLayout {
    public final byte a = 1;
    public final d09 b;

    public c09(Context context, f6c f6cVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, zdf.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        m7c.Y(textView, m7c.g(j6c.A6, 100), f6cVar);
        textView.setTextSize(1, 13.0f);
        le9.q(textView, 17, null, 2131743378);
        linearLayout.addView(textView, zdf.t(-1, -2, 0, 16, 17, 17, 16));
        d09 d09Var = new d09(f6cVar, context, false);
        this.b = d09Var;
        String M0 = on6.M0(2131743379, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new mq2(0, context.getDrawable(2131232323)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        d09Var.n.setText(spannableStringBuilder);
        linearLayout.addView(d09Var, zdf.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        b09 b09Var;
        b09 b09Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                d09 d09Var = this.b;
                if (d09Var.w && (b09Var2 = d09Var.r) != null) {
                    charSequence = b09Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (b09Var = d09Var.n) != null) {
                    charSequence = b09Var.getText();
                }
                if (charSequence != null) {
                    accessibilityNodeInfo.setText(charSequence);
                    if (getContentDescription() == null) {
                        accessibilityNodeInfo.setContentDescription(charSequence);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public c09(d09 d09Var, Context context) {
        super(context);
        this.b = d09Var;
    }
}
