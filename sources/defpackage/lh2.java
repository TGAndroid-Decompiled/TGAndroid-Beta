package defpackage;

import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class lh2 {
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout a;
    public final LinearLayout b;
    public final lf8 c;

    public lh2(ContextThemeWrapper contextThemeWrapper, no8 no8Var, lf8 lf8Var) {
        this.c = lf8Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, contextThemeWrapper);
        this.a = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232072, rf6.M0(2131753710, null), false, null);
        c.setOnClickListener(new u80(no8Var, (byte) 2));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View c6Var = new c6(contextThemeWrapper, (byte) 9);
        c6Var.setMinimumWidth(pm.M(196.0f));
        c6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c6Var.getLayoutParams();
        if (rf6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pm.M(8.0f);
        c6Var.setLayoutParams(layoutParams);
        LinearLayout linearLayout = new LinearLayout(contextThemeWrapper);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(linearLayout);
    }
}
