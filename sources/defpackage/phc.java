package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class phc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public phc(Drawable.ConstantState constantState) {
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
        qhc qhcVar = new qhc();
        qhcVar.b = (VectorDrawable) this.a.newDrawable();
        return qhcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        qhc qhcVar = new qhc();
        qhcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return qhcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        qhc qhcVar = new qhc();
        qhcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return qhcVar;
    }
}
