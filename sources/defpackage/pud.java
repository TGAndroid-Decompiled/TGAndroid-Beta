package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class pud extends TLMethod {
    public y4c channel;
    public boolean enabled;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return y1d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.toggleJoinToSend";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-456419968);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.enabled);
    }
}
