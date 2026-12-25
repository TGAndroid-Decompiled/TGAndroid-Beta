package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class jaa extends kp {
    public boolean s;
    public final io w;
    public final SaveToGallerySettingsActivity x;

    public jaa(SaveToGallerySettingsActivity saveToGallerySettingsActivity, Activity activity) {
        super(activity, true, true, false);
        this.x = saveToGallerySettingsActivity;
        this.w = new io(this);
        getDrawable().K = true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.s) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        io ioVar = this.w;
        ioVar.f(false, f);
        int i = d7c.s6;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.x;
        setTextColor(mr2.f(ioVar.c, saveToGallerySettingsActivity.getThemedColor(i), saveToGallerySettingsActivity.getThemedColor(d7c.h6)));
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        float f;
        if (this.s != z) {
            this.s = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.w.f(z2, f);
            invalidate();
        }
    }
}
