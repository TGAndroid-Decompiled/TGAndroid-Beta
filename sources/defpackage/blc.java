package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class blc extends TLObject {
    public TLRPC.ChatFull full_chat;
    public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
    public ArrayList<TLRPC.User> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "messages.chatFull";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.full_chat = TLRPC.ChatFull.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-438840932);
        this.full_chat.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
