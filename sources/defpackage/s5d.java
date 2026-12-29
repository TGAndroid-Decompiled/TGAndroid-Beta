package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class s5d extends TLObject {
    public int authorization_ttl_days;
    public ArrayList<isb> authorizations;

    @Override
    public final String getName() {
        return "account.authorizations";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.authorization_ttl_days = inputSerializedData.readInt32(z);
        this.authorizations = Vector.deserialize(inputSerializedData, new wxc((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1275039392);
        outputSerializedData.writeInt32(this.authorization_ttl_days);
        Vector.serialize(outputSerializedData, this.authorizations);
    }
}
