package defpackage;

import java.util.Collection;
import java.util.List;
public final class tz4 {
    public final List a;
    public final boolean b;

    public tz4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<d53> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (d53 d53Var : list2) {
                        if ((d53Var instanceof vz4) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    ji6.j("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (d53 d53Var2 : this.a) {
                }
                return;
            }
            return;
        }
        ji6.j("credentialOptions should not be empty");
        throw null;
    }
}
