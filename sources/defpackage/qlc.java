package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class qlc extends olc {
    public ArrayList<yfc> options;
    public String title;

    @Override
    public final String getName() {
        return "reportResultChooseOption";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.options = Vector.deserialize(inputSerializedData, new dpb((byte) 23), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-253435722);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.options);
    }
}
