package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
public final class crc extends TLObject {
    public long balance;
    public ArrayList<TLRPC.Chat> chats;
    private int flags;
    public String next_offset;
    public ArrayList<TL_wallet.walletTransaction> transactions;
    public ArrayList<TLRPC.User> users;

    public static crc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1126356389 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.transactions = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (crc) TLObject.TLdeserialize("wallet.transactions", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.transactions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.balance = inputSerializedData.readInt64(z);
        this.transactions = Vector.deserialize(inputSerializedData, new npc((byte) 13), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1126356389);
        int i = this.flags;
        if (this.next_offset != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.balance);
        Vector.serialize(outputSerializedData, this.transactions);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.next_offset);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
