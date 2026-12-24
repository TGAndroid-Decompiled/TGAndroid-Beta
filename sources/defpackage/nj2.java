package defpackage;

import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class nj2 {
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout a;
    public final LinearLayout b;
    public final nk8 c;

    public nj2(ContextThemeWrapper contextThemeWrapper, tt8 tt8Var, nk8 nk8Var) {
        this.c = nk8Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, contextThemeWrapper);
        this.a = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232071, wi6.M0(2131753742, null), false, null);
        c.setOnClickListener(new g80(tt8Var, (byte) 2));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(contextThemeWrapper, (byte) 7);
        b6Var.setMinimumWidth(bm.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (wi6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        LinearLayout linearLayout = new LinearLayout(contextThemeWrapper);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(linearLayout);
    }
}
