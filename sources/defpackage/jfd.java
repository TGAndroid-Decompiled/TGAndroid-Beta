package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class jfd extends ifd {
    public long hash;
    public ArrayList<c1d> themes;

    @Override
    public final String getName() {
        return "account.themes";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.themes = Vector.deserialize(inputSerializedData, new ddd((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1707242387);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.themes);
    }
}
