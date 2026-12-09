package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class hmc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public hmc(Drawable.ConstantState constantState) {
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
        imc imcVar = new imc();
        imcVar.b = (VectorDrawable) this.a.newDrawable();
        return imcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        imc imcVar = new imc();
        imcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return imcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        imc imcVar = new imc();
        imcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return imcVar;
    }
}
