package defpackage;

import android.view.ViewGroup;
public final class s7c extends ViewGroup.MarginLayoutParams {
    public int a;
    public byte b;

    public s7c(s7c s7cVar) {
        super((ViewGroup.MarginLayoutParams) s7cVar);
        this.a = 0;
        this.a = s7cVar.a;
    }

    public s7c(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
