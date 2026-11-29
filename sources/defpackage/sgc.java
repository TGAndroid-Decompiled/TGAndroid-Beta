package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class sgc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public sgc(Drawable.ConstantState constantState) {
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
        tgc tgcVar = new tgc();
        tgcVar.b = (VectorDrawable) this.a.newDrawable();
        return tgcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        tgc tgcVar = new tgc();
        tgcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return tgcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        tgc tgcVar = new tgc();
        tgcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return tgcVar;
    }
}
