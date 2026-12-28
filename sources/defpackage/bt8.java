package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bt8 extends FrameLayout {
    public final byte a = 1;
    public final ct8 b;

    public bt8(Context context, wie wieVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, nqh.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        cke.Y(textView, cke.g(aje.A6, 100), wieVar);
        textView.setTextSize(1, 13.0f);
        g59.p(textView, 17, null, 2131743305);
        linearLayout.addView(textView, nqh.t(-1, -2, 0, 16, 17, 17, 16));
        ct8 ct8Var = new ct8(wieVar, context, false);
        this.b = ct8Var;
        String M0 = ki6.M0(2131743306, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new so2(0, context.getDrawable(2131232324)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        ct8Var.n.setText(spannableStringBuilder);
        linearLayout.addView(ct8Var, nqh.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        at8 at8Var;
        at8 at8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                ct8 ct8Var = this.b;
                if (ct8Var.w && (at8Var2 = ct8Var.r) != null) {
                    charSequence = at8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (at8Var = ct8Var.n) != null) {
                    charSequence = at8Var.getText();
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

    public bt8(ct8 ct8Var, Context context) {
        super(context);
        this.b = ct8Var;
    }
}
