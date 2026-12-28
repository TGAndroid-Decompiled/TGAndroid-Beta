package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class u80 extends o71 {
    public final long e;

    public u80(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
