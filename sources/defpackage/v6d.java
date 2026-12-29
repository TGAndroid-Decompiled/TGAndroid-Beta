package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class v6d extends u6d {
    public ArrayList<Long> ids;

    @Override
    public final String getName() {
        return "account.savedMusicIds";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.ids = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1718786506);
        Vector.serializeLong(outputSerializedData, this.ids);
    }
}
