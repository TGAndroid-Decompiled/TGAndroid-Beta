package defpackage;

import android.view.ViewGroup;
import org.telegram.ui.Components.RadialProgressView;
public final class nec extends RadialProgressView {
    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = pl.m / 2;
    }
}
