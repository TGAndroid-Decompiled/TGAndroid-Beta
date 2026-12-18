package defpackage;

import java.util.Collection;
import java.util.List;
public final class u35 {
    public final List a;
    public final boolean b;

    public u35(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<h63> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (h63 h63Var : list2) {
                        if ((h63Var instanceof w35) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    nn6.k("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (h63 h63Var2 : this.a) {
                }
                return;
            }
            return;
        }
        nn6.k("credentialOptions should not be empty");
        throw null;
    }
}
