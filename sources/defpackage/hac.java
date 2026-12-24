package defpackage;

import android.view.ViewGroup;
public final class hac extends ViewGroup.MarginLayoutParams {
    public int a;
    public byte b;

    public hac(hac hacVar) {
        super((ViewGroup.MarginLayoutParams) hacVar);
        this.a = 0;
        this.a = hacVar.a;
    }

    public hac(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
