package defpackage;

import org.telegram.ui.Components.NumberTextView;
public final class v2a extends NumberTextView {
    public static final int x = 0;
    public int w;

    @Override
    public final void setTextColor(int i) {
        super.setTextColor(i);
        this.w = i;
    }
}
