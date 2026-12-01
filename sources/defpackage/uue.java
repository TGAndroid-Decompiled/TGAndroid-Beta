package defpackage;
public enum uue implements ehd {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);
    
    public final byte a;

    uue(int i) {
        this.a = i;
    }

    @Override
    public final int zza() {
        return this.a;
    }
}
