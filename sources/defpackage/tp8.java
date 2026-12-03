package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class tp8 extends FrameLayout {
    public final byte a = 1;
    public final up8 b;

    public tp8(Context context, stb stbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, sye.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        uub.Y(textView, uub.g(wtb.G6, 100), stbVar);
        textView.setTextSize(1, 13.0f);
        ep9.p(textView, 17, null, 2131743494);
        linearLayout.addView(textView, sye.t(-1, -2, 0, 16, 17, 17, 16));
        up8 up8Var = new up8(stbVar, context, false);
        this.b = up8Var;
        String M0 = qf6.M0(2131743495, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new no2(0, context.getDrawable(2131232317)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        up8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(up8Var, sye.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        sp8 sp8Var;
        sp8 sp8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                up8 up8Var = this.b;
                if (up8Var.r && (sp8Var2 = up8Var.h) != null) {
                    charSequence = sp8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (sp8Var = up8Var.f) != null) {
                    charSequence = sp8Var.getText();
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

    public tp8(up8 up8Var, Context context) {
        super(context);
        this.b = up8Var;
    }
}
