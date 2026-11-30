package defpackage;

import java.util.Collection;
import java.util.List;
public final class sw4 {
    public final List a;
    public final boolean b;

    public sw4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<u23> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (u23 u23Var : list2) {
                        if ((u23Var instanceof uw4) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    wd6.i("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (u23 u23Var2 : this.a) {
                }
                return;
            }
            return;
        }
        wd6.i("credentialOptions should not be empty");
        throw null;
    }
}
