package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
public final class d4a {
    public final ByteBuffer a;
    public final MediaCodec.BufferInfo b;

    public d4a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        this.a = byteBuffer;
        this.b = bufferInfo;
    }
}
