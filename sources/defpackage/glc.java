package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class glc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public glc(Drawable.ConstantState constantState) {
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
        hlc hlcVar = new hlc();
        hlcVar.b = (VectorDrawable) this.a.newDrawable();
        return hlcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        hlc hlcVar = new hlc();
        hlcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return hlcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        hlc hlcVar = new hlc();
        hlcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return hlcVar;
    }
}
