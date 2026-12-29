package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ftb extends etb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = (inputSerializedData.readInt32(z) & (-10)) | 2;
        this.geo = k3c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.period = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup = TLRPC.ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
