package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public class dlc extends wjc {
    public static final int constructor = -454524911;
    public ArrayList<zlc> items = new ArrayList<>();
    public boolean ordered;

    @Override
    public String getName() {
        return "pageBlockList";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.items = Vector.deserialize(inputSerializedData, new zgc((byte) 2), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-454524911);
        Vector.serialize(outputSerializedData, this.items);
    }
}
