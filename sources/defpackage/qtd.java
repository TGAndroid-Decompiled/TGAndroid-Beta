package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class qtd extends TLMethod {
    public y4c channel;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        jdd jddVar;
        if (-438840932 != i) {
            jddVar = null;
        } else {
            jddVar = new jdd();
        }
        return (jdd) TLObject.TLdeserialize("messages.chatFull", jddVar, inputSerializedData, i, z);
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
