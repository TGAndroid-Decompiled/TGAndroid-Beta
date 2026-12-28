package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class m3c extends k3c {
    public final byte a;

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputEncryptedFileBigUploaded";
            default:
                return "inputEncryptedFileUploaded";
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.id = inputSerializedData.readInt64(z);
                this.parts = inputSerializedData.readInt32(z);
                this.key_fingerprint = inputSerializedData.readInt32(z);
                return;
            default:
                this.id = inputSerializedData.readInt64(z);
                this.parts = inputSerializedData.readInt32(z);
                this.md5_checksum = inputSerializedData.readString(z);
                this.key_fingerprint = inputSerializedData.readInt32(z);
                return;
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(767652808);
                outputSerializedData.writeInt64(this.id);
                outputSerializedData.writeInt32(this.parts);
                outputSerializedData.writeInt32(this.key_fingerprint);
                return;
            default:
                outputSerializedData.writeInt32(1690108678);
                outputSerializedData.writeInt64(this.id);
                outputSerializedData.writeInt32(this.parts);
                outputSerializedData.writeString(this.md5_checksum);
                outputSerializedData.writeInt32(this.key_fingerprint);
                return;
        }
    }
}
