package defpackage;

import java.util.Arrays;
public final class b8e {
    public final elf a;
    public final Boolean b;
    public final gsf c;

    public b8e(byd bydVar) {
        this.a = (elf) bydVar.b;
        this.b = (Boolean) bydVar.c;
        this.c = (gsf) bydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b8e)) {
            return false;
        }
        b8e b8eVar = (b8e) obj;
        if (j6f.a(this.a, b8eVar.a) && j6f.a(this.b, b8eVar.b) && j6f.a(null, null) && j6f.a(this.c, b8eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
