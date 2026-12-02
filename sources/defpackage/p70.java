package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class p70 extends t61 {
    public final long e;

    public p70(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
