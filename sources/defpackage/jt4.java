package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class jt4 extends ImageView implements kt4 {
    @Override
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(mr2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
