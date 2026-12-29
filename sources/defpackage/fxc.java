package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class fxc extends rvc {
    private int flags;
    public ukc peer;
    public ArrayList<Integer> messages = new ArrayList<>();
    public ArrayList<Integer> sent_messages = new ArrayList<>();

    @Override
    public final String getName() {
        return "updateDeleteScheduledMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages = Vector.deserializeInt(inputSerializedData, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.sent_messages = Vector.deserializeInt(inputSerializedData, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-223929981);
        outputSerializedData.writeInt32(this.flags);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.messages);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.sent_messages);
        }
    }
}
