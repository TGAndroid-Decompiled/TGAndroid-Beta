package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ikd extends TLMethod {
    public ArrayList<String> msg_hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return crc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.getTransactionsByMsgHash";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1497663139);
        Vector.serializeString(outputSerializedData, this.msg_hash);
    }
}
