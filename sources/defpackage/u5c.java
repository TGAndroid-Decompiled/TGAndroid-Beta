package defpackage;

import android.view.ViewGroup;
public final class u5c extends ViewGroup.MarginLayoutParams {
    public int a;
    public byte b;

    public u5c(u5c u5cVar) {
        super((ViewGroup.MarginLayoutParams) u5cVar);
        this.a = 0;
        this.a = u5cVar.a;
    }

    public u5c(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
