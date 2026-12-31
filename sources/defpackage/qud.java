package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class qud extends oud {
    @Override
    public final String getName() {
        return "wallet.card";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.stickers = Vector.deserialize(inputSerializedData, new ctd((byte) 7), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.bg_nft_item = wud.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.address = inputSerializedData.readString(z);
        this.balance = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.staked_balance = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.monthly_profit = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(545746145);
        int i = this.flags;
        ArrayList<pud> arrayList = this.stickers;
        boolean z2 = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.bg_nft_item != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.stickers);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.bg_nft_item.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeInt64(this.balance);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.staked_balance);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.monthly_profit);
        }
    }
}
