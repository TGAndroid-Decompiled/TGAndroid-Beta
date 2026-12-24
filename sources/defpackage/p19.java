package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class p19 extends FrameLayout {
    public final byte a = 1;
    public final q19 b;

    public p19(Context context, h8c h8cVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, mgf.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        n9c.Y(textView, n9c.g(l8c.A6, 100), h8cVar);
        textView.setTextSize(1, 13.0f);
        dg9.q(textView, 17, null, 2131743302);
        linearLayout.addView(textView, mgf.t(-1, -2, 0, 16, 17, 17, 16));
        q19 q19Var = new q19(h8cVar, context, false);
        this.b = q19Var;
        String M0 = xo6.M0(2131743303, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new pr2(0, context.getDrawable(2131232324)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        q19Var.n.setText(spannableStringBuilder);
        linearLayout.addView(q19Var, mgf.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        o19 o19Var;
        o19 o19Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                q19 q19Var = this.b;
                if (q19Var.w && (o19Var2 = q19Var.r) != null) {
                    charSequence = o19Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (o19Var = q19Var.n) != null) {
                    charSequence = o19Var.getText();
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

    public p19(q19 q19Var, Context context) {
        super(context);
        this.b = q19Var;
    }
}
