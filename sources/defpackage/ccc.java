package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class ccc extends x9c {
    public ArrayList<j3c> folder_peers;
    public int pts;
    public int pts_count;

    @Override
    public final String getName() {
        return "updateFolderPeers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.folder_peers = Vector.deserialize(inputSerializedData, new b1c((byte) 8), z);
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(422972864);
        Vector.serialize(outputSerializedData, this.folder_peers);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
    }
}
