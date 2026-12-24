package defpackage;

import android.view.ViewGroup;
public final class f3c extends ViewGroup.MarginLayoutParams {
    public h3c a;
    public h3c b;

    public f3c() {
        super(-2, -2);
        h3c h3cVar = h3c.e;
        this.a = h3cVar;
        this.b = h3cVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = h3cVar;
        this.b = h3cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f3c.class != obj.getClass()) {
            return false;
        }
        f3c f3cVar = (f3c) obj;
        if (this.b.equals(f3cVar.b) && this.a.equals(f3cVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
