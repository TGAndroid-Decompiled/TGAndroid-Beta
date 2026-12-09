package defpackage;

import android.view.ViewGroup;
public final class irb extends ViewGroup.MarginLayoutParams {
    public krb a;
    public krb b;

    public irb() {
        super(-2, -2);
        krb krbVar = krb.e;
        this.a = krbVar;
        this.b = krbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = krbVar;
        this.b = krbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || irb.class != obj.getClass()) {
            return false;
        }
        irb irbVar = (irb) obj;
        if (this.b.equals(irbVar.b) && this.a.equals(irbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
