package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class rqc extends lqc {
    @Override
    public final String getName() {
        return "sendMessageGamePlayAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-580219064);
    }
}
