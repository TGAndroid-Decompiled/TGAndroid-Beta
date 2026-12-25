package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class dyc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public dyc(Drawable.ConstantState constantState) {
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
        eyc eycVar = new eyc();
        eycVar.b = (VectorDrawable) this.a.newDrawable();
        return eycVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        eyc eycVar = new eyc();
        eycVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return eycVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        eyc eycVar = new eyc();
        eycVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return eycVar;
    }
}
