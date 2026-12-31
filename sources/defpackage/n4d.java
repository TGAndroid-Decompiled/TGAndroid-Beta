package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class n4d extends a2d {
    public c2c call;
    public ArrayList<xyb> participants;
    public int version;

    @Override
    public final String getName() {
        return "updateGroupCallParticipants";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = c2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.participants = Vector.deserialize(inputSerializedData, new zgc((byte) 22), z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-219423922);
        this.call.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.participants);
        outputSerializedData.writeInt32(this.version);
    }
}
