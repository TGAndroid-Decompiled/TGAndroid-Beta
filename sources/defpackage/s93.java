package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class s93 extends x26 implements ku4 {
    public final byte b;
    public final na3 c;

    public s93(na3 na3Var, byte b) {
        super(0);
        this.b = b;
        this.c = na3Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((xf4) this.c.j.getValue()).c;
            default:
                uf4 uf4Var = this.c.a;
                File canonicalFile = ((File) uf4Var.c.invoke()).getCanonicalFile();
                synchronized (uf4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = uf4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new xf4(canonicalFile, uf4Var.a, (iv5) uf4Var.b.invoke(canonicalFile), new tf4(canonicalFile, (byte) 0));
        }
    }
}
