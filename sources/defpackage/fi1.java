package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.tl.TL_stories;
public final class fi1 extends la {
    public final String c;
    public final TL_stories.Boost d;
    public gkc e;
    public boolean f;
    public final int g;

    public fi1(TL_stories.Boost boost, boolean z, int i) {
        super(5, true);
        this.d = boost;
        this.f = z;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        gkc gkcVar;
        boolean z = this.f;
        if (this != obj) {
            if (obj != null && fi1.class == obj.getClass()) {
                fi1 fi1Var = (fi1) obj;
                TL_stories.Boost boost = fi1Var.d;
                boolean z2 = fi1Var.f;
                gkc gkcVar2 = this.e;
                if (gkcVar2 != null && (gkcVar = fi1Var.e) != null) {
                    if (gkcVar2.id == gkcVar.id && z == z2) {
                        return true;
                    }
                    return false;
                }
                TL_stories.Boost boost2 = this.d;
                if (boost2 != null && boost != null) {
                    if (boost2.id.hashCode() == boost.id.hashCode() && z == z2 && this.g == fi1Var.g) {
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

    public fi1(int i, String str) {
        super(i, false);
        this.c = str;
    }
}
