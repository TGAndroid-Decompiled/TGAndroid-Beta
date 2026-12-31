package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class gjd extends TLObject {
    public long amount;
    public bnc assigned_to;
    public rvc backdrop;
    public boolean bot_allowed;
    public ArrayList<iqb> chats;
    public long crypto_amount;
    public String crypto_currency;
    public String currency;
    private int flags;
    public boolean is_assigned_to_my_wallet;
    public String owner_address;
    public int purchase_date;
    public String url;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "fragment.collectibleInfo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.bot_allowed = TLObject.hasFlag(readInt32, 1);
        this.is_assigned_to_my_wallet = TLObject.hasFlag(this.flags, 16);
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (1170331218 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.backdrop = (rvc) TLObject.TLdeserialize("shareThemeBackdropOption", tLObject, inputSerializedData, readInt322, z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.assigned_to = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.owner_address = inputSerializedData.readString(z);
        }
        this.purchase_date = inputSerializedData.readInt32(z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
        this.crypto_currency = inputSerializedData.readString(z);
        this.crypto_amount = inputSerializedData.readInt64(z);
        this.url = inputSerializedData.readString(z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(1651093407);
        boolean z3 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.bot_allowed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.is_assigned_to_my_wallet);
        this.flags = flag2;
        if (this.backdrop != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z);
        this.flags = flag3;
        if (this.assigned_to != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 4, z2);
        this.flags = flag4;
        if (this.owner_address == null) {
            z3 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 8, z3);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.backdrop.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.assigned_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.owner_address);
        }
        outputSerializedData.writeInt32(this.purchase_date);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeString(this.crypto_currency);
        outputSerializedData.writeInt64(this.crypto_amount);
        outputSerializedData.writeString(this.url);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
