package defpackage;

import java.util.Collection;
import java.util.List;
public final class rz4 {
    public final List a;
    public final boolean b;

    public rz4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<d53> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (d53 d53Var : list2) {
                        if ((d53Var instanceof tz4) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    hi6.j("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (d53 d53Var2 : this.a) {
                }
                return;
            }
            return;
        }
        hi6.j("credentialOptions should not be empty");
        throw null;
    }
}
