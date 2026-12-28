package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class a4e extends TLMethod {
    public int msg_id;
    public p5c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (523819625 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (ged) TLObject.TLdeserialize("messages.transcribedAudio", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.transcribeAudio";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(647928393);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
