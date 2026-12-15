package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class doc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public doc(Drawable.ConstantState constantState) {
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
        eoc eocVar = new eoc();
        eocVar.b = (VectorDrawable) this.a.newDrawable();
        return eocVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        eoc eocVar = new eoc();
        eocVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return eocVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        eoc eocVar = new eoc();
        eocVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return eocVar;
    }
}
