package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class k90 extends s81 {
    public final long e;

    public k90(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
