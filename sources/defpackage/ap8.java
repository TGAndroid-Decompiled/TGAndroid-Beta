package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ap8 extends FrameLayout {
    public final byte a = 1;
    public final bp8 b;

    public ap8(Context context, vsb vsbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, rxe.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        xtb.Y(textView, xtb.g(zsb.G6, 100), vsbVar);
        textView.setTextSize(1, 13.0f);
        jm9.p(textView, 17, null, 2131743503);
        linearLayout.addView(textView, rxe.t(-1, -2, 0, 16, 17, 17, 16));
        bp8 bp8Var = new bp8(vsbVar, context, false);
        this.b = bp8Var;
        String M0 = ue6.M0(2131743504, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new zn2(0, context.getDrawable(2131232317)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        bp8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(bp8Var, rxe.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        zo8 zo8Var;
        zo8 zo8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                bp8 bp8Var = this.b;
                if (bp8Var.r && (zo8Var2 = bp8Var.h) != null) {
                    charSequence = zo8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (zo8Var = bp8Var.f) != null) {
                    charSequence = zo8Var.getText();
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

    public ap8(bp8 bp8Var, Context context) {
        super(context);
        this.b = bp8Var;
    }
}
