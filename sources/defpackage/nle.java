package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class nle extends TLMethod {
    public int flags;
    public String token;
    public long x;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return gzc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stats.loadAsyncGraph";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1646092192);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.token);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.x);
        }
    }
}
