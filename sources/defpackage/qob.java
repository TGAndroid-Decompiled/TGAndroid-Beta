package defpackage;

import android.view.ViewGroup;
public final class qob extends ViewGroup.MarginLayoutParams {
    public sob a;
    public sob b;

    public qob() {
        super(-2, -2);
        sob sobVar = sob.e;
        this.a = sobVar;
        this.b = sobVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = sobVar;
        this.b = sobVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qob.class != obj.getClass()) {
            return false;
        }
        qob qobVar = (qob) obj;
        if (this.b.equals(qobVar.b) && this.a.equals(qobVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
