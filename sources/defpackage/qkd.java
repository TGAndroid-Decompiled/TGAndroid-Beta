package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class qkd extends TLObject {
    public ArrayList<k2d> users;
    public ArrayList<vuc> views;

    @Override
    public final String getName() {
        return "stories.storyViews";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.views = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-560009955);
        Vector.serialize(outputSerializedData, this.views);
        Vector.serialize(outputSerializedData, this.users);
    }
}
