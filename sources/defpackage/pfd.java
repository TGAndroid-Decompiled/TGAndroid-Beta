package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class pfd extends ofd {
    public ArrayList<iqc> collections;

    @Override
    public final String getName() {
        return "payments.starGiftCollections";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.collections = Vector.deserialize(inputSerializedData, new ncd((byte) 17), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1977011469);
        Vector.serialize(outputSerializedData, this.collections);
    }
}
