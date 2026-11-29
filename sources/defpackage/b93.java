package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class b93 extends x06 implements us4 {
    public final byte b;
    public final w93 c;

    public b93(w93 w93Var, byte b) {
        super(0);
        this.b = b;
        this.c = w93Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((he4) this.c.j.getValue()).c;
            default:
                ee4 ee4Var = this.c.a;
                File canonicalFile = ((File) ee4Var.c.invoke()).getCanonicalFile();
                synchronized (ee4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = ee4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new he4(canonicalFile, ee4Var.a, (it5) ee4Var.b.invoke(canonicalFile), new de4(canonicalFile, (byte) 0));
        }
    }
}
