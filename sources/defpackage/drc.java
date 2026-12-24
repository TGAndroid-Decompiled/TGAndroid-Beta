package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class drc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public drc(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override
    public final Drawable newDrawable() {
        erc ercVar = new erc();
        ercVar.b = (VectorDrawable) this.a.newDrawable();
        return ercVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        erc ercVar = new erc();
        ercVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return ercVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        erc ercVar = new erc();
        ercVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return ercVar;
    }
}
