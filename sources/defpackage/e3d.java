package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class e3d extends TLMethod {
    public int from_version;
    public String lang_code;
    public String lang_pack;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return v5c.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "langpack.getDifference";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-845657435);
        outputSerializedData.writeString(this.lang_pack);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.from_version);
    }
}
