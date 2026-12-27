package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class h2c extends e2c {
    public ArrayList<TLRPC.Reaction> reactions = new ArrayList<>();

    @Override
    public final String getName() {
        return "chatReactionsSome";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.reactions = Vector.deserialize(inputSerializedData, new cld((byte) 4), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1713193015);
        Vector.serialize(outputSerializedData, this.reactions);
    }
}
