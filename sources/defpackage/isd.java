package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class isd extends TLObject {
    public znc phone_call;
    public ArrayList<s8d> users;

    public static isd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-326966976 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (isd) TLObject.TLdeserialize("phone.phoneCall", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.phoneCall";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.phone_call = znc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-326966976);
        this.phone_call.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
