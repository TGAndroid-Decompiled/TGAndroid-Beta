package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hid extends TLMethod {
    public int id;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1070138683 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (b3c) TLObject.TLdeserialize("exportedStoryLink", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.exportStoryLink";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2072899360);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
    }
}
