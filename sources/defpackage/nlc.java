package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class nlc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public nlc(Drawable.ConstantState constantState) {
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
        olc olcVar = new olc();
        olcVar.b = (VectorDrawable) this.a.newDrawable();
        return olcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        olc olcVar = new olc();
        olcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return olcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        olc olcVar = new olc();
        olcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return olcVar;
    }
}
