package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class gkd extends fkd {
    public ArrayList<puc> albums;
    public long hash;

    @Override
    public final String getName() {
        return "stories.albums";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.albums = Vector.deserialize(inputSerializedData, new akd((byte) 1), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1013417414);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.albums);
    }
}
