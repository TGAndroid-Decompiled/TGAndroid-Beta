package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class m9e extends TLMethod {
    public rzb app;
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-347034123 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (ild) TLObject.TLdeserialize("messages.botApp", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getBotApp";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(889046467);
        this.app.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.hash);
    }
}
