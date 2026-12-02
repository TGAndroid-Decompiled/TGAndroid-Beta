package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class rjc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public rjc(Drawable.ConstantState constantState) {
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
        sjc sjcVar = new sjc();
        sjcVar.b = (VectorDrawable) this.a.newDrawable();
        return sjcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        sjc sjcVar = new sjc();
        sjcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return sjcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        sjc sjcVar = new sjc();
        sjcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return sjcVar;
    }
}
