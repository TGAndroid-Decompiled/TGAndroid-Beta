package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class clc extends TLObject {
    public int count;
    public ArrayList<TLRPC.TL_chatInviteImporter> importers;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "messages.chatInviteImporters";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.importers = Vector.deserialize(inputSerializedData, new fjc((byte) 10), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2118733814);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.importers);
        Vector.serialize(outputSerializedData, this.users);
    }
}
