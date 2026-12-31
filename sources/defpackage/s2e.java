package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class s2e extends TLMethod {
    public c0c channel;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qld qldVar;
        if (-438840932 != i) {
            qldVar = null;
        } else {
            qldVar = new qld();
        }
        return (qld) TLObject.TLdeserialize("messages.chatFull", qldVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.getFullChannel";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(141781513);
        this.channel.serializeToStream(outputSerializedData);
    }
}
