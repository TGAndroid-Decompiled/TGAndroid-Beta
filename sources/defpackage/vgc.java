package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
public final class vgc extends TLObject {
    public ArrayList<TLRPC.Chat> chats;
    public ArrayList<TL_account.TL_businessChatLink> links;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "account.businessChatLinks";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.links = Vector.deserialize(inputSerializedData, new b1c((byte) 13), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-331111727);
        Vector.serialize(outputSerializedData, this.links);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
