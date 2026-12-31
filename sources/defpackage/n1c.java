package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class n1c extends l1c {
    public final byte a;

    public n1c(byte b) {
        this.a = b;
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputEncryptedFileLocation";
            default:
                return "inputSecureFileLocation";
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                return;
            default:
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                return;
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-182231723);
                outputSerializedData.writeInt64(this.id);
                outputSerializedData.writeInt64(this.access_hash);
                return;
            default:
                outputSerializedData.writeInt32(-876089816);
                outputSerializedData.writeInt64(this.id);
                outputSerializedData.writeInt64(this.access_hash);
                return;
        }
    }
}
