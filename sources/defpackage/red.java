package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class red extends qed {
    public TLRPC.TL_textWithEntities reason;

    @Override
    public final String getName() {
        return "payments.checkCanSendGiftResultFail";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.reason = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-706379148);
        this.reason.serializeToStream(outputSerializedData);
    }
}
