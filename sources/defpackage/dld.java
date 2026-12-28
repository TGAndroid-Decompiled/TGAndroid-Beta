package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class dld extends TLMethod {
    public String format;
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return m4d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.getThemes";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1913054296);
        outputSerializedData.writeString(this.format);
        outputSerializedData.writeInt64(this.hash);
    }
}
