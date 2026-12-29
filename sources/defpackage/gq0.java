package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.tl.TL_stories;
public final class gq0 extends la {
    public final String c;
    public final TL_stories.Boost d;
    public ymc e;
    public boolean f;
    public final int g;

    public gq0(TL_stories.Boost boost, boolean z, int i) {
        super(5, true);
        this.d = boost;
        this.f = z;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        ymc ymcVar;
        boolean z = this.f;
        if (this != obj) {
            if (obj != null && gq0.class == obj.getClass()) {
                gq0 gq0Var = (gq0) obj;
                TL_stories.Boost boost = gq0Var.d;
                boolean z2 = gq0Var.f;
                ymc ymcVar2 = this.e;
                if (ymcVar2 != null && (ymcVar = gq0Var.e) != null) {
                    if (ymcVar2.id == ymcVar.id && z == z2) {
                        return true;
                    }
                    return false;
                }
                TL_stories.Boost boost2 = this.d;
                if (boost2 != null && boost != null) {
                    if (boost2.id.hashCode() == boost.id.hashCode() && z == z2 && this.g == gq0Var.g) {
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

    public gq0(int i, String str) {
        super(i, false);
        this.c = str;
    }
}
