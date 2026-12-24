package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
public final class mo extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public mo(Drawable.ConstantState constantState) {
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
        no noVar = new no(null);
        Drawable newDrawable = this.a.newDrawable();
        noVar.b = newDrawable;
        newDrawable.setCallback(noVar.e);
        return noVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        no noVar = new no(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        noVar.b = newDrawable;
        newDrawable.setCallback(noVar.e);
        return noVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        no noVar = new no(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        noVar.b = newDrawable;
        newDrawable.setCallback(noVar.e);
        return noVar;
    }
}
