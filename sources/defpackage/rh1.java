package defpackage;

import j$.util.Objects;
public final class rh1 extends na {
    public final String c;
    public final glb d;
    public upc e;
    public boolean f;
    public final int g;

    public rh1(glb glbVar, boolean z, int i) {
        super(5, true);
        this.d = glbVar;
        this.f = z;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        upc upcVar;
        boolean z = this.f;
        if (this != obj) {
            if (obj != null && rh1.class == obj.getClass()) {
                rh1 rh1Var = (rh1) obj;
                glb glbVar = rh1Var.d;
                boolean z2 = rh1Var.f;
                upc upcVar2 = this.e;
                if (upcVar2 != null && (upcVar = rh1Var.e) != null) {
                    if (upcVar2.id == upcVar.id && z == z2) {
                        return true;
                    }
                    return false;
                }
                glb glbVar2 = this.d;
                if (glbVar2 != null && glbVar != null) {
                    if (glbVar2.id.hashCode() == glbVar.id.hashCode() && z == z2 && this.g == rh1Var.g) {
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

    public rh1(int i, String str) {
        super(i, false);
        this.c = str;
    }
}
