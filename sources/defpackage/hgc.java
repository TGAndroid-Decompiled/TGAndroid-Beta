package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class hgc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public hgc(Drawable.ConstantState constantState) {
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
        igc igcVar = new igc();
        igcVar.b = (VectorDrawable) this.a.newDrawable();
        return igcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        igc igcVar = new igc();
        igcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return igcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        igc igcVar = new igc();
        igcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return igcVar;
    }
}
