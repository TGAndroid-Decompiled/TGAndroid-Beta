package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class c7d extends TLMethod {
    public ArrayList<n4c> id = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Messages.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getMessages";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1673946374);
        Vector.serialize(outputSerializedData, this.id);
    }
}
