package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class erd extends TLObject {
    public long execution_allowance;
    public int expires_at;
    public long fine;
    private int flags;
    public long forward_amount;
    public grd gasless_message;
    public grd message;
    public String offer_address;
    public long offer_id;
    public long rent_budget;

    public static erd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-27885105 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (erd) TLObject.TLdeserialize("payments.starGiftOnchainOfferTx", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.starGiftOnchainOfferTx";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.offer_id = inputSerializedData.readInt64(z);
        this.offer_address = inputSerializedData.readString(z);
        this.expires_at = inputSerializedData.readInt32(z);
        this.message = grd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.gasless_message = grd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.rent_budget = inputSerializedData.readInt64(z);
            this.execution_allowance = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.forward_amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fine = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-27885105);
        int i = this.flags;
        if (this.gasless_message != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 8, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.offer_id);
        outputSerializedData.writeString(this.offer_address);
        outputSerializedData.writeInt32(this.expires_at);
        this.message.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.gasless_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.rent_budget);
            outputSerializedData.writeInt64(this.execution_allowance);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.forward_amount);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.fine);
        }
    }
}
