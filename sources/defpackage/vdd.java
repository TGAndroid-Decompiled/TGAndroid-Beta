package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vdd extends udd {
    public final byte a;

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "messages.sentEncryptedFile";
            default:
                return "messages.sentEncryptedMessage";
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.date = inputSerializedData.readInt32(z);
                this.file = mzb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                return;
            default:
                this.date = inputSerializedData.readInt32(z);
                return;
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1802240206);
                outputSerializedData.writeInt32(this.date);
                this.file.serializeToStream(outputSerializedData);
                return;
            default:
                outputSerializedData.writeInt32(1443858741);
                outputSerializedData.writeInt32(this.date);
                return;
        }
    }
}
