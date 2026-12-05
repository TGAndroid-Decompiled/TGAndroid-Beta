package defpackage;

import java.util.Collection;
import java.util.List;
public final class sy4 {
    public final List a;
    public final boolean b;

    public sy4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<i43> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (i43 i43Var : list2) {
                        if ((i43Var instanceof uy4) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    zf6.i("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (i43 i43Var2 : this.a) {
                }
                return;
            }
            return;
        }
        zf6.i("credentialOptions should not be empty");
        throw null;
    }
}
