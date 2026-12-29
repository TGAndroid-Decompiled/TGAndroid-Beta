package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class n7d extends TLObject {
    public ArrayList<y4d> authorizations;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "account.webAuthorizations";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.authorizations = Vector.deserialize(inputSerializedData, new wxc((byte) 18), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-313079300);
        Vector.serialize(outputSerializedData, this.authorizations);
        Vector.serialize(outputSerializedData, this.users);
    }
}
