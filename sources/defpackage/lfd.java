package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class lfd extends jfd {
    @Override
    public final String getName() {
        return "payments.starGiftActiveAuctionsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-617358640);
    }
}
