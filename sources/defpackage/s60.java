package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class s60 extends w51 {
    public final long e;

    public s60(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
