package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class p77 extends jgc {
    public final byte a;

    public p77(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.user_id = inputSerializedData.readInt64(z);
                this.id = inputSerializedData.readInt32(z);
                this.storyItem = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.via_mention = inputSerializedData.readBool(z);
                this.peer = gg7.w1(zhf.w0).C1(this.user_id);
                return;
            default:
                this.user_id = inputSerializedData.readInt64(z);
                this.id = inputSerializedData.readInt32(z);
                this.storyItem = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                return;
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-946147811);
                outputSerializedData.writeInt64(this.user_id);
                outputSerializedData.writeInt32(this.id);
                this.storyItem.serializeToStream(outputSerializedData);
                outputSerializedData.writeBool(this.via_mention);
                return;
            default:
                outputSerializedData.writeInt32(-946147809);
                outputSerializedData.writeInt64(this.user_id);
                outputSerializedData.writeInt32(this.id);
                this.storyItem.serializeToStream(outputSerializedData);
                return;
        }
    }
}
