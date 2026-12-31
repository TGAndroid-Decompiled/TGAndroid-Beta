package defpackage;

import org.telegram.ui.ActionBar.ActionBarLayout;
public final class m6 extends a44 {
    public final ActionBarLayout a;

    public m6(ActionBarLayout actionBarLayout) {
        super(null);
        this.a = actionBarLayout;
    }

    @Override
    public final void updateSheetsVisibility() {
        super.updateSheetsVisibility();
        this.a.invalidate();
    }
}
