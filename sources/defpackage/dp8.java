package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class dp8 extends FrameLayout {
    public final byte a = 1;
    public final ep8 b;

    public dp8(Context context, ysb ysbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, uxe.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        aub.Y(textView, aub.g(ctb.G6, 100), ysbVar);
        textView.setTextSize(1, 13.0f);
        mm9.p(textView, 17, null, 2131743503);
        linearLayout.addView(textView, uxe.t(-1, -2, 0, 16, 17, 17, 16));
        ep8 ep8Var = new ep8(ysbVar, context, false);
        this.b = ep8Var;
        String M0 = ve6.M0(2131743504, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new zn2(0, context.getDrawable(2131232317)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        ep8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(ep8Var, uxe.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        cp8 cp8Var;
        cp8 cp8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                ep8 ep8Var = this.b;
                if (ep8Var.r && (cp8Var2 = ep8Var.h) != null) {
                    charSequence = cp8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (cp8Var = ep8Var.f) != null) {
                    charSequence = cp8Var.getText();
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

    public dp8(ep8 ep8Var, Context context) {
        super(context);
        this.b = ep8Var;
    }
}
