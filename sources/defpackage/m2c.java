package defpackage;

import android.view.ViewGroup;
public final class m2c extends ViewGroup.MarginLayoutParams {
    public int a;
    public byte b;

    public m2c(m2c m2cVar) {
        super((ViewGroup.MarginLayoutParams) m2cVar);
        this.a = 0;
        this.a = m2cVar.a;
    }

    public m2c(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
