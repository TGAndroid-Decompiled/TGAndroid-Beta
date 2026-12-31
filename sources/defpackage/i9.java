package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public abstract class i9 {
    public boolean a;
    public Object b;

    public i9(Context context, j63 j63Var, boolean z) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, z ? 1 : 0, j63Var, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new d7(this, (byte) 4));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new mm2(this, (byte) 13));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
        k(actionBarPopupWindow$ActionBarPopupWindowLayout);
        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.b = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        o8Var.setOutsideTouchable(true);
        o8Var.setClippingEnabled(true);
        o8Var.setInputMethodMode(2);
        o8Var.setSoftInputMode(0);
        o8Var.getContentView().setFocusableInTouchMode(true);
        if (pm.E1()) {
            o8Var.setFocusable(true);
        }
        o8Var.setOnDismissListener(new a7(this, (byte) 4));
    }

    public final void a() {
        o8 o8Var = (o8) this.b;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    public abstract void b();

    public abstract View c();

    public abstract p57 d();

    public abstract uib e();

    public abstract CharSequence g();

    public abstract CharSequence h();

    public abstract void i();

    public abstract boolean j();

    public abstract void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout);

    public abstract void m(View view);

    public abstract void n(int i);

    public abstract void o(CharSequence charSequence);

    public abstract void q(int i);

    public abstract void r(CharSequence charSequence);

    public abstract void s(boolean z);

    public void l() {
    }
}
