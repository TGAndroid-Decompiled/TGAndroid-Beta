package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bv8 extends FrameLayout {
    public final byte a = 1;
    public final cv8 b;

    public bv8(Context context, k0c k0cVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, n6f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        r1c.Y(textView, r1c.g(p0c.A6, 100), k0cVar);
        textView.setTextSize(1, 13.0f);
        nu9.q(textView, 17, null, 2131743333);
        linearLayout.addView(textView, n6f.t(-1, -2, 0, 16, 17, 17, 16));
        cv8 cv8Var = new cv8(k0cVar, context, false);
        this.b = cv8Var;
        String M0 = wi6.M0(2131743334, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new gp2(0, context.getDrawable(2131232323)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        cv8Var.n.setText(spannableStringBuilder);
        linearLayout.addView(cv8Var, n6f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        av8 av8Var;
        av8 av8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                cv8 cv8Var = this.b;
                if (cv8Var.w && (av8Var2 = cv8Var.r) != null) {
                    charSequence = av8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (av8Var = cv8Var.n) != null) {
                    charSequence = av8Var.getText();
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

    public bv8(cv8 cv8Var, Context context) {
        super(context);
        this.b = cv8Var;
    }
}
