package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ht8 extends FrameLayout {
    public final byte a = 1;
    public final it8 b;

    public ht8(Context context, yxb yxbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, h3f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        ezb.Y(textView, ezb.g(cyb.A6, 100), yxbVar);
        textView.setTextSize(1, 13.0f);
        ps9.p(textView, 17, null, 2131743414);
        linearLayout.addView(textView, h3f.t(-1, -2, 0, 16, 17, 17, 16));
        it8 it8Var = new it8(yxbVar, context, false);
        this.b = it8Var;
        String M0 = hi6.M0(2131743415, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new ip2(0, context.getDrawable(2131232319)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        it8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(it8Var, h3f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        gt8 gt8Var;
        gt8 gt8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                it8 it8Var = this.b;
                if (it8Var.r && (gt8Var2 = it8Var.h) != null) {
                    charSequence = gt8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (gt8Var = it8Var.f) != null) {
                    charSequence = gt8Var.getText();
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

    public ht8(it8 it8Var, Context context) {
        super(context);
        this.b = it8Var;
    }
}
