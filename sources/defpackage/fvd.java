package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class fvd extends TLObject {
    public ArrayList<t1d> requests;
    public u1d session;

    @Override
    public final String getName() {
        return "wallet.tonConnectPending";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.session = u1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.requests = Vector.deserialize(inputSerializedData, new ctd((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2050952924);
        this.session.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.requests);
    }
}
