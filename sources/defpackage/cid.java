package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cid extends TLMethod {
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1014513586 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (ypc) TLObject.TLdeserialize("stories.canSendStoryCount", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.canSendStory";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(820732912);
        this.peer.serializeToStream(outputSerializedData);
    }
}
