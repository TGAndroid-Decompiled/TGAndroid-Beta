package defpackage;

import java.util.Collection;
import java.util.List;
public final class t05 {
    public final List a;
    public final boolean b;

    public t05(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                List<g43> list2 = list;
                int i = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (g43 g43Var : list2) {
                        if ((g43Var instanceof v05) && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                if (i > 0 && i != this.a.size()) {
                    ej6.j("Digital Credential Option cannot be used with other credential option.");
                    throw null;
                }
                for (g43 g43Var2 : this.a) {
                }
                return;
            }
            return;
        }
        ej6.j("credentialOptions should not be empty");
        throw null;
    }
}
