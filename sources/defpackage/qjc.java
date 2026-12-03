package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class qjc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public qjc(Drawable.ConstantState constantState) {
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
        rjc rjcVar = new rjc();
        rjcVar.b = (VectorDrawable) this.a.newDrawable();
        return rjcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        rjc rjcVar = new rjc();
        rjcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return rjcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        rjc rjcVar = new rjc();
        rjcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return rjcVar;
    }
}
