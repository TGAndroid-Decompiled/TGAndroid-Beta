package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class p80 extends d71 {
    public final long e;

    public p80(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
