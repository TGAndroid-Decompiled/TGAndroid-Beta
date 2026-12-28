package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class gcc extends ibc {
    public boolean active;
    public long call_id;
    public boolean missed;
    public ArrayList<cic> other_participants;

    @Override
    public final String getName() {
        return "messageActionConferenceCall";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.missed = TLObject.hasFlag(readInt32, 1);
        this.active = TLObject.hasFlag(this.flags, 2);
        this.video = TLObject.hasFlag(this.flags, 16);
        this.call_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.duration = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.other_participants = Vector.deserialize(inputSerializedData, new j57((byte) 26), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(805187450);
        int flag = TLObject.setFlag(this.flags, 1, this.missed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.active);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.video);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt64(this.call_id);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.duration);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.other_participants);
        }
    }
}
