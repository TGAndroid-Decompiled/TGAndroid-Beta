package defpackage;

import android.view.ViewGroup;
public final class bqe extends ViewGroup.MarginLayoutParams {
    public dqe a;
    public dqe b;

    public bqe() {
        super(-2, -2);
        dqe dqeVar = dqe.e;
        this.a = dqeVar;
        this.b = dqeVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = dqeVar;
        this.b = dqeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bqe.class != obj.getClass()) {
            return false;
        }
        bqe bqeVar = (bqe) obj;
        if (this.b.equals(bqeVar.b) && this.a.equals(bqeVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
