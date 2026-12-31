package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public class olc extends wjc {
    public ArrayList<wjc> items = new ArrayList<>();

    @Override
    public final String getName() {
        return "pageBlockSlideshow";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.items = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
        this.caption = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(52401552);
        Vector.serialize(outputSerializedData, this.items);
        this.caption.serializeToStream(outputSerializedData);
    }
}
