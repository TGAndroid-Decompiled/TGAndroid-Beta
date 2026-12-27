package defpackage;

import android.view.ViewGroup;
public final class kmd extends ViewGroup.MarginLayoutParams {
    public mmd a;
    public mmd b;

    public kmd() {
        super(-2, -2);
        mmd mmdVar = mmd.e;
        this.a = mmdVar;
        this.b = mmdVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = mmdVar;
        this.b = mmdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kmd.class != obj.getClass()) {
            return false;
        }
        kmd kmdVar = (kmd) obj;
        if (this.b.equals(kmdVar.b) && this.a.equals(kmdVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
