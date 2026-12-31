package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class d3d extends a2d {
    public uuc action;
    public long chat_id;
    public bnc from_id;

    @Override
    public final String getName() {
        return "updateChatUserTyping";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
        this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.action = uuc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2092401936);
        outputSerializedData.writeInt64(this.chat_id);
        this.from_id.serializeToStream(outputSerializedData);
        this.action.serializeToStream(outputSerializedData);
    }
}
