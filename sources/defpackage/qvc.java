package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_agent;
public final class qvc extends TLMethod {
    public String provider;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_agent.settings.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "agent.disconnect";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1698892007);
        outputSerializedData.writeString(this.provider);
    }
}
