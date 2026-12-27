package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ipc extends TLObject {
    public String key;
    public String url;

    @Override
    public final String getName() {
        return "phone.groupCallStreamRtmpUrl";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.key = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(767505458);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeString(this.key);
    }
}
