package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.tl.TL_stories;
public final class gi1 extends la {
    public final String c;
    public final TL_stories.Boost d;
    public ymc e;
    public boolean f;
    public final int g;

    public gi1(TL_stories.Boost boost, boolean z, int i) {
        super(5, true);
        this.d = boost;
        this.f = z;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        ymc ymcVar;
        boolean z = this.f;
        if (this != obj) {
            if (obj != null && gi1.class == obj.getClass()) {
                gi1 gi1Var = (gi1) obj;
                TL_stories.Boost boost = gi1Var.d;
                boolean z2 = gi1Var.f;
                ymc ymcVar2 = this.e;
                if (ymcVar2 != null && (ymcVar = gi1Var.e) != null) {
                    if (ymcVar2.id == ymcVar.id && z == z2) {
                        return true;
                    }
                    return false;
                }
                TL_stories.Boost boost2 = this.d;
                if (boost2 != null && boost != null) {
                    if (boost2.id.hashCode() == boost.id.hashCode() && z == z2 && this.g == gi1Var.g) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.d, this.e, Boolean.valueOf(this.f), Integer.valueOf(this.g));
    }

    public gi1(int i, String str) {
        super(i, false);
        this.c = str;
    }
}
