package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class rie extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public rie(Drawable.ConstantState constantState) {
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
        sie sieVar = new sie();
        sieVar.b = (VectorDrawable) this.a.newDrawable();
        return sieVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        sie sieVar = new sie();
        sieVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return sieVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        sie sieVar = new sie();
        sieVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return sieVar;
    }
}
