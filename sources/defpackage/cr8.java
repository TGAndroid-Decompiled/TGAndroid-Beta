package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class cr8 extends FrameLayout {
    public final byte a = 1;
    public final dr8 b;

    public cr8(Context context, hvb hvbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, j0f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        jwb.Y(textView, jwb.g(lvb.G6, 100), hvbVar);
        textView.setTextSize(1, 13.0f);
        io9.p(textView, 17, null, 2131743452);
        linearLayout.addView(textView, j0f.t(-1, -2, 0, 16, 17, 17, 16));
        dr8 dr8Var = new dr8(hvbVar, context, false);
        this.b = dr8Var;
        String M0 = ag6.M0(2131743453, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new no2(0, context.getDrawable(2131232317)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        dr8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(dr8Var, j0f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        br8 br8Var;
        br8 br8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                dr8 dr8Var = this.b;
                if (dr8Var.r && (br8Var2 = dr8Var.h) != null) {
                    charSequence = br8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (br8Var = dr8Var.f) != null) {
                    charSequence = br8Var.getText();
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

    public cr8(dr8 dr8Var, Context context) {
        super(context);
        this.b = dr8Var;
    }
}
