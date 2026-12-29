package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class jdd extends TLObject {
    public dxb full_chat;
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "messages.chatFull";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.full_chat = dxb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-438840932);
        this.full_chat.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
