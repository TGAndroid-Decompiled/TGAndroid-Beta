package defpackage;

import java.io.IOException;
public class n0f extends IOException {
    public static n0f a() {
        return new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static n0f b() {
        return new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static n0f c() {
        return new IOException("Protocol message had invalid UTF-8.");
    }
}
