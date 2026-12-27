package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class gbc extends x9c {
    public TLRPC.InputGroupCall call;
    public ArrayList<Integer> messages;

    @Override
    public final String getName() {
        return "updateDeleteGroupCallMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = TLRPC.InputGroupCall.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1048963372);
        this.call.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.messages);
    }
}
