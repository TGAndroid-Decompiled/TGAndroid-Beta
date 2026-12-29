package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class scc extends pcc {
    @Override
    public final String getName() {
        return "jsonNull";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1064139624);
    }
}
