package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class s93 extends h36 implements tu4 {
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
                return ((hg4) this.c.j.getValue()).c;
            default:
                eg4 eg4Var = this.c.a;
                File canonicalFile = ((File) eg4Var.c.invoke()).getCanonicalFile();
                synchronized (eg4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = eg4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new hg4(canonicalFile, eg4Var.a, (rv5) eg4Var.b.invoke(canonicalFile), new dg4(canonicalFile, (byte) 0));
        }
    }
}
