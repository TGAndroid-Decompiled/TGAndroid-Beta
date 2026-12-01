package defpackage;

import java.util.Collection;
import java.util.List;
public final class ox4 {
    public final List a;
    public final boolean b;

    public ox4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<o33> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (o33 o33Var : list2) {
                        if ((o33Var instanceof qx4) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    te6.j("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (o33 o33Var2 : this.a) {
                }
                return;
            }
            return;
        }
        te6.j("credentialOptions should not be empty");
        throw null;
    }
}
