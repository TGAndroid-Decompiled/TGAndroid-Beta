package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class c2c extends a2c {
    @Override
    public final String getName() {
        return "channelLocationEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1078612597);
    }
}
