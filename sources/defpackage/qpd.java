package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class qpd extends TLObject {
    public ArrayList<TLRPC.TL_textWithEntities> result = new ArrayList<>();

    @Override
    public final String getName() {
        return "messages.translateResult";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.result = Vector.deserialize(inputSerializedData, new ppd((byte) 0), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(870003448);
        Vector.serialize(outputSerializedData, this.result);
    }
}
