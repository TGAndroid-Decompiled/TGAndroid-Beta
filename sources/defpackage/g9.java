package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public abstract class g9 {
    public boolean a;
    public Object b;

    public g9(Context context, y73 y73Var, boolean z) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, z ? 1 : 0, y73Var, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new b7(this, (byte) 4));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ao2(this, (byte) 13));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
        k(actionBarPopupWindow$ActionBarPopupWindowLayout);
        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.b = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        m8Var.setOutsideTouchable(true);
        m8Var.setClippingEnabled(true);
        m8Var.setInputMethodMode(2);
        m8Var.setSoftInputMode(0);
        m8Var.getContentView().setFocusableInTouchMode(true);
        if (nm.E1()) {
            m8Var.setFocusable(true);
        }
        m8Var.setOnDismissListener(new y6(this, (byte) 4));
    }

    public final void a() {
        m8 m8Var = (m8) this.b;
        if (m8Var != null) {
            m8Var.d(true);
        }
    }

    public abstract void b();

    public abstract View c();

    public abstract p97 d();

    public abstract fqb e();

    public abstract CharSequence f();

    public abstract CharSequence g();

    public abstract void h();

    public abstract boolean i();

    public abstract void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout);

    public abstract void m(View view);

    public abstract void o(int i);

    public abstract void p(CharSequence charSequence);

    public abstract void q(int i);

    public abstract void r(CharSequence charSequence);

    public abstract void s(boolean z);

    public void l() {
    }
}
