package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class a80 extends e71 {
    public final long e;

    public a80(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
