package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class oa3 extends o56 implements rv4 {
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
                return ((fh4) this.c.j.getValue()).c;
            default:
                ch4 ch4Var = this.c.a;
                File canonicalFile = ((File) ch4Var.c.invoke()).getCanonicalFile();
                synchronized (ch4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = ch4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new fh4(canonicalFile, ch4Var.a, (xx5) ch4Var.b.invoke(canonicalFile), new bh4(canonicalFile, (byte) 0));
        }
    }
}
