package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class aoc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public aoc(Drawable.ConstantState constantState) {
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
        boc bocVar = new boc();
        bocVar.b = (VectorDrawable) this.a.newDrawable();
        return bocVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        boc bocVar = new boc();
        bocVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return bocVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        boc bocVar = new boc();
        bocVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return bocVar;
    }
}
