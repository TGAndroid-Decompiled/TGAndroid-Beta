package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class vqd extends TLMethod {
    public String model;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return y7d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "agent.setModel";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(561927239);
        outputSerializedData.writeString(this.model);
    }
}
