package defpackage;

import android.view.ViewGroup;
public final class e1c extends ViewGroup.MarginLayoutParams {
    public g1c a;
    public g1c b;

    public e1c() {
        super(-2, -2);
        g1c g1cVar = g1c.e;
        this.a = g1cVar;
        this.b = g1cVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = g1cVar;
        this.b = g1cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e1c.class != obj.getClass()) {
            return false;
        }
        e1c e1cVar = (e1c) obj;
        if (this.b.equals(e1cVar.b) && this.a.equals(e1cVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
