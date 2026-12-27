package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public final class ooc extends noc {
    public ArrayList<TL_stars.TL_starGiftCollection> collections;

    @Override
    public final String getName() {
        return "payments.starGiftCollections";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.collections = Vector.deserialize(inputSerializedData, new fjc((byte) 24), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1977011469);
        Vector.serialize(outputSerializedData, this.collections);
    }
}
