package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class sp8 extends FrameLayout {
    public final byte a = 1;
    public final tp8 b;

    public sp8(Context context, rtb rtbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, sye.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        uub.Y(textView, uub.g(wtb.G6, 100), rtbVar);
        textView.setTextSize(1, 13.0f);
        cn9.q(textView, 17, null, 2131743497);
        linearLayout.addView(textView, sye.t(-1, -2, 0, 16, 17, 17, 16));
        tp8 tp8Var = new tp8(rtbVar, context, false);
        this.b = tp8Var;
        String M0 = of6.M0(2131743498, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new mo2(0, context.getDrawable(2131232317)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        tp8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(tp8Var, sye.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        rp8 rp8Var;
        rp8 rp8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                tp8 tp8Var = this.b;
                if (tp8Var.r && (rp8Var2 = tp8Var.h) != null) {
                    charSequence = rp8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (rp8Var = tp8Var.f) != null) {
                    charSequence = rp8Var.getText();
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

    public sp8(tp8 tp8Var, Context context) {
        super(context);
        this.b = tp8Var;
    }
}
