package defpackage;

import java.util.Collection;
import java.util.List;
public final class s05 {
    public final List a;
    public final boolean b;

    public s05(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<f43> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (f43 f43Var : list2) {
                        if ((f43Var instanceof u05) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    ji6.l("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (f43 f43Var2 : this.a) {
                }
                return;
            }
            return;
        }
        ji6.l("credentialOptions should not be empty");
        throw null;
    }
}
