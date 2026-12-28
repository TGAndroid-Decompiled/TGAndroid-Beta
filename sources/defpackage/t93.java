package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class t93 extends x56 implements uw4 {
    public final byte b;
    public final oa3 c;

    public t93(oa3 oa3Var, byte b) {
        super(0);
        this.b = b;
        this.c = oa3Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((yh4) this.c.j.getValue()).c;
            default:
                vh4 vh4Var = this.c.a;
                File canonicalFile = ((File) vh4Var.c.invoke()).getCanonicalFile();
                synchronized (vh4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = vh4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new yh4(canonicalFile, vh4Var.a, (ny5) vh4Var.b.invoke(canonicalFile), new uh4(canonicalFile, (byte) 0));
        }
    }
}
