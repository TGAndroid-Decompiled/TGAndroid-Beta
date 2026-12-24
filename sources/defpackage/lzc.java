package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class lzc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public lzc(Drawable.ConstantState constantState) {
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
        mzc mzcVar = new mzc();
        mzcVar.b = (VectorDrawable) this.a.newDrawable();
        return mzcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        mzc mzcVar = new mzc();
        mzcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return mzcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        mzc mzcVar = new mzc();
        mzcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return mzcVar;
    }
}
