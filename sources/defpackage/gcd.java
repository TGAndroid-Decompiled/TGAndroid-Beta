package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class gcd extends TLObject {
    public ArrayList<bxb> chats;
    public ArrayList<xnc> urls;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "help.recentMeUrls";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.urls = Vector.deserialize(inputSerializedData, new u9d((byte) 14), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(235081943);
        Vector.serialize(outputSerializedData, this.urls);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
