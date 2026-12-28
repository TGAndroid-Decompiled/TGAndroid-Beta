package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class dac extends y9c {
    public ArrayList<x9c> value = new ArrayList<>();

    @Override
    public final String getName() {
        return "jsonObject";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.value = Vector.deserialize(inputSerializedData, new dpb((byte) 15), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1715350371);
        Vector.serialize(outputSerializedData, this.value);
    }
}
