package defpackage;

import android.view.ViewGroup;
public final class vgc extends ViewGroup.MarginLayoutParams {
    public int a;
    public byte b;

    public vgc(vgc vgcVar) {
        super((ViewGroup.MarginLayoutParams) vgcVar);
        this.a = 0;
        this.a = vgcVar.a;
    }

    public vgc(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
