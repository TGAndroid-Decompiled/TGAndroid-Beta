package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class vcf extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public vcf(Drawable.ConstantState constantState) {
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
        wcf wcfVar = new wcf();
        wcfVar.b = (VectorDrawable) this.a.newDrawable();
        return wcfVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        wcf wcfVar = new wcf();
        wcfVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return wcfVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        wcf wcfVar = new wcf();
        wcfVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return wcfVar;
    }
}
