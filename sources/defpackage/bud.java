package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
public final class bud extends aud {
    public NativeByteBuffer bytes;

    @Override
    public final void freeResources() {
        NativeByteBuffer nativeByteBuffer;
        if (!this.disableFree && (nativeByteBuffer = this.bytes) != null) {
            nativeByteBuffer.reuse();
            this.bytes = null;
        }
    }

    @Override
    public final String getName() {
        return "upload.cdnFile";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bytes = inputSerializedData.readByteBuffer(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1449145777);
        outputSerializedData.writeByteBuffer(this.bytes);
    }
}
