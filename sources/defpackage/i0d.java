package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class i0d extends TLMethod {
    public a4c chatlist;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new gc7((byte) 26));
    }

    @Override
    public final String getName() {
        return "chatlists.getLeaveChatlistSuggestions";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-37955820);
        this.chatlist.serializeToStream(outputSerializedData);
    }
}
