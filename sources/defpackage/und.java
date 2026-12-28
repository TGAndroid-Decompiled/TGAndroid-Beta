package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class und extends TLMethod {
    public String key;
    public String provider;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return e5d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "agent.connect";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-14388756);
        outputSerializedData.writeString(this.provider);
        outputSerializedData.writeString(this.key);
    }
}
