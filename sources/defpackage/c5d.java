package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class c5d extends b5d {
    public long hash;
    public ArrayList<z4d> providers;

    @Override
    public final String getName() {
        return "agent.providers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.providers = Vector.deserialize(inputSerializedData, new vsc((byte) 22), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2027776014);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.providers);
    }
}
