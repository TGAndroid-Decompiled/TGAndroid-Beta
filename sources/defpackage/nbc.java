package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nbc extends mbc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.via_giveaway = TLObject.hasFlag(readInt32, 1);
        this.unclaimed = TLObject.hasFlag(this.flags, 32);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.boost_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.days = inputSerializedData.readInt32(z) * 30;
        this.slug = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.currency = inputSerializedData.readString(z);
            this.amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.cryptoCurrency = inputSerializedData.readString(z);
            this.cryptoAmount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
