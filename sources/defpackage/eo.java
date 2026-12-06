package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
public final class eo extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public eo(Drawable.ConstantState constantState) {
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
        fo foVar = new fo(null);
        Drawable newDrawable = this.a.newDrawable();
        foVar.b = newDrawable;
        newDrawable.setCallback(foVar.e);
        return foVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        fo foVar = new fo(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        foVar.b = newDrawable;
        newDrawable.setCallback(foVar.e);
        return foVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        fo foVar = new fo(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        foVar.b = newDrawable;
        newDrawable.setCallback(foVar.e);
        return foVar;
    }
}
