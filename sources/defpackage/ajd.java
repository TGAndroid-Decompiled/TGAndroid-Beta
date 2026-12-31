package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class ajd extends zid {
    public ArrayList<cjd> categories;
    public ArrayList<Integer> selected;

    @Override
    public final String getName() {
        return "feed.interestCategories";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.categories = Vector.deserialize(inputSerializedData, new mid((byte) 3), z);
        this.selected = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-323604576);
        Vector.serialize(outputSerializedData, this.categories);
        Vector.serializeInt(outputSerializedData, this.selected);
    }
}
