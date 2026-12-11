package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class es8 extends FrameLayout {
    public final byte a = 1;
    public final fs8 b;

    public es8(Context context, ewb ewbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, b1f.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        hxb.Y(textView, hxb.g(jwb.G6, 100), ewbVar);
        textView.setTextSize(1, 13.0f);
        gp9.q(textView, 17, null, 2131743430);
        linearLayout.addView(textView, b1f.t(-1, -2, 0, 16, 17, 17, 16));
        fs8 fs8Var = new fs8(ewbVar, context, false);
        this.b = fs8Var;
        String M0 = jh6.M0(2131743431, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new wo2(0, context.getDrawable(2131232319)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        fs8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(fs8Var, b1f.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        ds8 ds8Var;
        ds8 ds8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                fs8 fs8Var = this.b;
                if (fs8Var.r && (ds8Var2 = fs8Var.h) != null) {
                    charSequence = ds8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (ds8Var = fs8Var.f) != null) {
                    charSequence = ds8Var.getText();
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

    public es8(fs8 fs8Var, Context context) {
        super(context);
        this.b = fs8Var;
    }
}
