package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class oa3 extends n56 implements qv4 {
    public final byte b;
    public final jb3 c;

    public oa3(jb3 jb3Var, byte b) {
        super(0);
        this.b = b;
        this.c = jb3Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((eh4) this.c.j.getValue()).c;
            default:
                bh4 bh4Var = this.c.a;
                File canonicalFile = ((File) bh4Var.c.invoke()).getCanonicalFile();
                synchronized (bh4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = bh4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new eh4(canonicalFile, bh4Var.a, (wx5) bh4Var.b.invoke(canonicalFile), new ah4(canonicalFile, (byte) 0));
        }
    }
}
