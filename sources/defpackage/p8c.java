package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class p8c extends m8c {
    public long amount;
    public p5c boost_peer;
    public String currency;
    public int flags;
    public TLRPC.TL_textWithEntities message;
    public ArrayList<b9c> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "inputStorePaymentPremiumGiftCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new dpb((byte) 9), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.boost_peer = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75955309);
        outputSerializedData.writeInt32(this.flags);
        Vector.serialize(outputSerializedData, this.users);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.boost_peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
