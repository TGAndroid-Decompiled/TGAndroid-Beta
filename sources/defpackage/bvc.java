package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class bvc extends uuc {
    @Override
    public final String getName() {
        return "sendMessageGeoLocationAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(393186209);
    }
}
