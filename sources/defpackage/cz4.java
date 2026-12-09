package defpackage;

import java.util.Collection;
import java.util.List;
public final class cz4 {
    public final List a;
    public final boolean b;

    public cz4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<r43> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (r43 r43Var : list2) {
                        if ((r43Var instanceof ez4) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    jh6.j("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (r43 r43Var2 : this.a) {
                }
                return;
            }
            return;
        }
        jh6.j("credentialOptions should not be empty");
        throw null;
    }
}
