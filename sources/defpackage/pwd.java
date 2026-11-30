package defpackage;

import java.util.Arrays;
public final class pwd {
    public final m0f a;
    public final Boolean b;
    public final y4f c;

    public pwd(ewd ewdVar) {
        this.a = (m0f) ewdVar.b;
        this.b = (Boolean) ewdVar.c;
        this.c = (y4f) ewdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pwd)) {
            return false;
        }
        pwd pwdVar = (pwd) obj;
        if (txe.a(this.a, pwdVar.a) && txe.a(this.b, pwdVar.b) && txe.a(null, null) && txe.a(this.c, pwdVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
