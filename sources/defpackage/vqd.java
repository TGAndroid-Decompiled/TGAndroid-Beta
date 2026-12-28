package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class vqd extends TLMethod {
    public h2c channel;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        pad padVar;
        if (-438840932 != i) {
            padVar = null;
        } else {
            padVar = new pad();
        }
        return (pad) TLObject.TLdeserialize("messages.chatFull", padVar, inputSerializedData, i, z);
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
