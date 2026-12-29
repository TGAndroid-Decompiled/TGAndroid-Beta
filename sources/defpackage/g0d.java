package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class g0d extends rvc {
    public int date;
    private int flags;
    public ArrayList<Integer> messages;
    public int pts;
    public int pts_count;

    @Override
    public final String getName() {
        return "updateReadMessagesContents";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.messages = Vector.deserializeInt(inputSerializedData, z);
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.date = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-131960447);
        outputSerializedData.writeInt32(this.flags);
        Vector.serializeInt(outputSerializedData, this.messages);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.date);
        }
    }
}
