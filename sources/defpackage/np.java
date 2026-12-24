package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
public final class np extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public np(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override
    public final Drawable newDrawable() {
        op opVar = new op(null);
        Drawable newDrawable = this.a.newDrawable();
        opVar.b = newDrawable;
        newDrawable.setCallback(opVar.e);
        return opVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        op opVar = new op(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        opVar.b = newDrawable;
        newDrawable.setCallback(opVar.e);
        return opVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        op opVar = new op(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        opVar.b = newDrawable;
        newDrawable.setCallback(opVar.e);
        return opVar;
    }
}
