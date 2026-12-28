package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class mjd extends TLObject {
    public ArrayList<d2d> addresses;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "wallet.userAddresses";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.addresses = Vector.deserialize(inputSerializedData, new dhd((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1836156075);
        Vector.serialize(outputSerializedData, this.addresses);
        Vector.serialize(outputSerializedData, this.users);
    }
}
