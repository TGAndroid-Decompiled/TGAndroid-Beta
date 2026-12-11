package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class aa3 extends p46 implements bv4 {
    public final byte b;
    public final va3 c;

    public aa3(va3 va3Var, byte b) {
        super(0);
        this.b = b;
        this.c = va3Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((og4) this.c.j.getValue()).c;
            default:
                lg4 lg4Var = this.c.a;
                File canonicalFile = ((File) lg4Var.c.invoke()).getCanonicalFile();
                synchronized (lg4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = lg4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new og4(canonicalFile, lg4Var.a, (yw5) lg4Var.b.invoke(canonicalFile), new kg4(canonicalFile, (byte) 0));
        }
    }
}
