package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class g8e extends TLMethod {
    public h4c call;
    public ArrayList<b9c> users;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.inviteToGroupCall";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2067345760);
        this.call.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
