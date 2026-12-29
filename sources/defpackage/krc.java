package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class krc extends jrc {
    public ArrayList<irc> backdrops;
    public int hash;

    @Override
    public final String getName() {
        return "shareThemeBackdrops";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.backdrops = Vector.deserialize(inputSerializedData, new xrb((byte) 25), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1427448608);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.backdrops);
    }
}
