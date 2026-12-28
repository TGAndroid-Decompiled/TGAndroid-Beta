package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class s4c extends l4c {
    public int flags;
    public long gift_id;
    public boolean hide_name;
    public boolean include_upgrade;
    public TLRPC.TL_textWithEntities message;
    public p5c peer;

    @Override
    public final String getName() {
        return "inputInvoiceStarGift";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.hide_name = TLObject.hasFlag(readInt32, 1);
        this.include_upgrade = TLObject.hasFlag(this.flags, 4);
        this.peer = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.gift_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-396206446);
        int flag = TLObject.setFlag(this.flags, 1, this.hide_name);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.include_upgrade);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.gift_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
