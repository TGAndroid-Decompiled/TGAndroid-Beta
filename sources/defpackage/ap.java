package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
public final class ap extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public ap(Drawable.ConstantState constantState) {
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
        bp bpVar = new bp(null);
        Drawable newDrawable = this.a.newDrawable();
        bpVar.b = newDrawable;
        newDrawable.setCallback(bpVar.e);
        return bpVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        bp bpVar = new bp(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        bpVar.b = newDrawable;
        newDrawable.setCallback(bpVar.e);
        return bpVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        bp bpVar = new bp(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        bpVar.b = newDrawable;
        newDrawable.setCallback(bpVar.e);
        return bpVar;
    }
}
