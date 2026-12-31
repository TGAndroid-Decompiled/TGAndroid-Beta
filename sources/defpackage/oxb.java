package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class oxb extends TLObject {
    public int flags;
    public ArrayList<bnc> peers;
    public boolean revoked;
    public String title;
    public String url;

    public static oxb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (206668204 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.peers = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (oxb) TLObject.TLdeserialize("exportedChatlistInvite", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "exportedChatlistInvite";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
        this.peers = Vector.deserialize(inputSerializedData, new u27((byte) 26), z);
        this.revoked = TLObject.hasFlag(this.flags, 1);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(206668204);
        int flag = TLObject.setFlag(this.flags, 1, this.revoked);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.url);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
