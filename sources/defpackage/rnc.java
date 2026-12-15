package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class rnc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public rnc(Drawable.ConstantState constantState) {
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
        snc sncVar = new snc();
        sncVar.b = (VectorDrawable) this.a.newDrawable();
        return sncVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        snc sncVar = new snc();
        sncVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return sncVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        snc sncVar = new snc();
        sncVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return sncVar;
    }
}
