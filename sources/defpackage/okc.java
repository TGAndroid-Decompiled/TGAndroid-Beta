package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class okc extends TLObject {
    public ArrayList<TLRPC.Chat> chats;
    public ArrayList<TLRPC.RecentMeUrl> urls;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "help.recentMeUrls";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.urls = Vector.deserialize(inputSerializedData, new fjc((byte) 6), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(235081943);
        Vector.serialize(outputSerializedData, this.urls);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
