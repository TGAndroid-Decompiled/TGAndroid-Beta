package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class kt8 extends FrameLayout {
    public final byte a = 1;
    public final lt8 b;

    public kt8(Context context, cyb cybVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, l3f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        izb.Y(textView, izb.g(gyb.A6, 100), cybVar);
        textView.setTextSize(1, 13.0f);
        ss9.p(textView, 17, null, 2131743414);
        linearLayout.addView(textView, l3f.t(-1, -2, 0, 16, 17, 17, 16));
        lt8 lt8Var = new lt8(cybVar, context, false);
        this.b = lt8Var;
        String M0 = ki6.M0(2131743415, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new ip2(0, context.getDrawable(2131232319)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        lt8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(lt8Var, l3f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        jt8 jt8Var;
        jt8 jt8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                lt8 lt8Var = this.b;
                if (lt8Var.r && (jt8Var2 = lt8Var.h) != null) {
                    charSequence = jt8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (jt8Var = lt8Var.f) != null) {
                    charSequence = jt8Var.getText();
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

    public kt8(lt8 lt8Var, Context context) {
        super(context);
        this.b = lt8Var;
    }
}
