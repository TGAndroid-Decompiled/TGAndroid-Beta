package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class pyc extends rvc {
    public ArrayList<byte[]> options;
    public ukc peer;
    public long poll_id;
    public ArrayList<Integer> positions;
    public int qts;

    @Override
    public final String getName() {
        return "updateMessagePollVote";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.poll_id = inputSerializedData.readInt64(z);
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.options = Vector.deserializeByteArray(inputSerializedData, z);
        this.positions = Vector.deserializeInt(inputSerializedData, z);
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1989799956);
        outputSerializedData.writeInt64(this.poll_id);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeByteArray(outputSerializedData, this.options);
        Vector.serializeInt(outputSerializedData, this.positions);
        outputSerializedData.writeInt32(this.qts);
    }
}
