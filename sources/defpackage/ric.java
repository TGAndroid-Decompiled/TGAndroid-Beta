package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class ric extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public ric(Drawable.ConstantState constantState) {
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
        sic sicVar = new sic();
        sicVar.b = (VectorDrawable) this.a.newDrawable();
        return sicVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        sic sicVar = new sic();
        sicVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return sicVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        sic sicVar = new sic();
        sicVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return sicVar;
    }
}
