package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class e9f extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public e9f(Drawable.ConstantState constantState) {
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
        f9f f9fVar = new f9f();
        f9fVar.b = (VectorDrawable) this.a.newDrawable();
        return f9fVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        f9f f9fVar = new f9f();
        f9fVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return f9fVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        f9f f9fVar = new f9f();
        f9fVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return f9fVar;
    }
}
