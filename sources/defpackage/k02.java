package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class k02 extends o8 {
    public final ChatActivityEnterView p;

    public k02(ChatActivityEnterView chatActivityEnterView, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = chatActivityEnterView;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.N0.invalidate();
    }
}
