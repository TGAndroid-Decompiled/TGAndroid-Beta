package defpackage;
public final class g6f extends na {
    public final fyb c;

    public g6f(int i, fyb fybVar) {
        super(i, true);
        this.c = fybVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g6f.class == obj.getClass()) {
            g6f g6fVar = (g6f) obj;
            int i = this.a;
            if (i == g6fVar.a && i == 0 && this.c.id == g6fVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
