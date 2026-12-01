package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class uic extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public uic(Drawable.ConstantState constantState) {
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
        vic vicVar = new vic();
        vicVar.b = (VectorDrawable) this.a.newDrawable();
        return vicVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        vic vicVar = new vic();
        vicVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return vicVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        vic vicVar = new vic();
        vicVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return vicVar;
    }
}
