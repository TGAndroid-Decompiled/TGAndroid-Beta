package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class m19 extends FrameLayout {
    public final byte a = 1;
    public final n19 b;

    public m19(Context context, krd krdVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, tzg.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        qsd.Y(textView, qsd.g(ord.A6, 100), krdVar);
        textView.setTextSize(1, 13.0f);
        de9.p(textView, 17, null, 2131743305);
        linearLayout.addView(textView, tzg.t(-1, -2, 0, 16, 17, 17, 16));
        n19 n19Var = new n19(krdVar, context, false);
        this.b = n19Var;
        String M0 = qo6.M0(2131743306, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new hr2(0, context.getDrawable(2131232324)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        n19Var.n.setText(spannableStringBuilder);
        linearLayout.addView(n19Var, tzg.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        l19 l19Var;
        l19 l19Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                n19 n19Var = this.b;
                if (n19Var.w && (l19Var2 = n19Var.r) != null) {
                    charSequence = l19Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (l19Var = n19Var.n) != null) {
                    charSequence = l19Var.getText();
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

    public m19(n19 n19Var, Context context) {
        super(context);
        this.b = n19Var;
    }
}
