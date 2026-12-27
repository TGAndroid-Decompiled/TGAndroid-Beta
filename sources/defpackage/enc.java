package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class enc extends dnc {
    public ArrayList<TLRPC.Document> gifs;
    public long hash;

    @Override
    public final String getName() {
        return "messages.savedGifs";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.gifs = Vector.deserialize(inputSerializedData, new akd((byte) 24), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2069878259);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.gifs);
    }
}
