package defpackage;

import java.util.Collection;
import java.util.List;
public final class iy4 {
    public final List a;
    public final boolean b;

    public iy4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<h43> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (h43 h43Var : list2) {
                        if ((h43Var instanceof ky4) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    nf6.i("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (h43 h43Var2 : this.a) {
                }
                return;
            }
            return;
        }
        nf6.i("credentialOptions should not be empty");
        throw null;
    }
}
