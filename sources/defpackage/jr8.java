package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class jr8 extends FrameLayout {
    public final byte a = 1;
    public final kr8 b;

    public jr8(Context context, nvb nvbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, n0f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        qwb.Y(textView, qwb.g(svb.G6, 100), nvbVar);
        textView.setTextSize(1, 13.0f);
        to9.q(textView, 17, null, 2131743453);
        linearLayout.addView(textView, n0f.t(-1, -2, 0, 16, 17, 17, 16));
        kr8 kr8Var = new kr8(nvbVar, context, false);
        this.b = kr8Var;
        String M0 = fg6.M0(2131743454, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new ro2(0, context.getDrawable(2131232317)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        kr8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(kr8Var, n0f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        ir8 ir8Var;
        ir8 ir8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                kr8 kr8Var = this.b;
                if (kr8Var.r && (ir8Var2 = kr8Var.h) != null) {
                    charSequence = ir8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (ir8Var = kr8Var.f) != null) {
                    charSequence = ir8Var.getText();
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

    public jr8(kr8 kr8Var, Context context) {
        super(context);
        this.b = kr8Var;
    }
}
