package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class oid extends TLObject {
    public byte[] body;
    public String destination;
    private int flags;
    public nid init_state;
    public int mode;
    public long value;

    public static oid a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-2003007979 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (oid) TLObject.TLdeserialize("payments.starGiftOnchainOfferTxMessage", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.starGiftOnchainOfferTxMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        this.destination = inputSerializedData.readString(z);
        this.value = inputSerializedData.readInt64(z);
        this.mode = inputSerializedData.readInt32(z);
        this.body = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (148300917 != readInt32) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.init_state = (nid) TLObject.TLdeserialize("payments.starGiftOnchainOfferTxInitState", tLObject, inputSerializedData, readInt32, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-2003007979);
        int i = this.flags;
        if (this.init_state != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.destination);
        outputSerializedData.writeInt64(this.value);
        outputSerializedData.writeInt32(this.mode);
        outputSerializedData.writeByteArray(this.body);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.init_state.serializeToStream(outputSerializedData);
        }
    }
}
