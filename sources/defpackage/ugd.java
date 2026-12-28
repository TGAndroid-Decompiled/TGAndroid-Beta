package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ugd extends TLObject {
    public wic phone_call;
    public ArrayList<qzc> users;

    public static ugd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-326966976 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (ugd) TLObject.TLdeserialize("phone.phoneCall", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.phoneCall";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.phone_call = wic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-326966976);
        this.phone_call.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
