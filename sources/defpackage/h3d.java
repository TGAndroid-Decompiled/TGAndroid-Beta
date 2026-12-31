package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class h3d extends a2d {
    public long channel_id;
    public ArrayList<Integer> messages;
    public int pts;
    public int pts_count;

    @Override
    public final String getName() {
        return "updateDeleteChannelMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.messages = Vector.deserializeInt(inputSerializedData, z);
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1020437742);
        outputSerializedData.writeInt64(this.channel_id);
        Vector.serializeInt(outputSerializedData, this.messages);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
    }
}
