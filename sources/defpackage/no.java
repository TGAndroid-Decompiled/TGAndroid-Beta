package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
public final class no extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public no(Drawable.ConstantState constantState) {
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
        oo ooVar = new oo(null);
        Drawable newDrawable = this.a.newDrawable();
        ooVar.b = newDrawable;
        newDrawable.setCallback(ooVar.e);
        return ooVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        oo ooVar = new oo(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        ooVar.b = newDrawable;
        newDrawable.setCallback(ooVar.e);
        return ooVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        oo ooVar = new oo(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        ooVar.b = newDrawable;
        newDrawable.setCallback(ooVar.e);
        return ooVar;
    }
}
