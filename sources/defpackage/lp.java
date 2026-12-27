package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
public final class lp extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public lp(Drawable.ConstantState constantState) {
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
        mp mpVar = new mp(null);
        Drawable newDrawable = this.a.newDrawable();
        mpVar.b = newDrawable;
        newDrawable.setCallback(mpVar.e);
        return mpVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        mp mpVar = new mp(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        mpVar.b = newDrawable;
        newDrawable.setCallback(mpVar.e);
        return mpVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        mp mpVar = new mp(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        mpVar.b = newDrawable;
        newDrawable.setCallback(mpVar.e);
        return mpVar;
    }
}
