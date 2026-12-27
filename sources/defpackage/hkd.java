package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class hkd extends TLMethod {
    public ArrayList<String> id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return crc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.getTransactionsByIDs";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2128811338);
        Vector.serializeString(outputSerializedData, this.id);
    }
}
