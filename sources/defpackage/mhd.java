package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class mhd extends khd {
    @Override
    public final String getName() {
        return "payments.checkCanSendGiftResultOk";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(927967149);
    }
}
