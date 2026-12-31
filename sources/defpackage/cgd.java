package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class cgd extends bgd {
    public long hash;
    public ArrayList<ikb> tones = new ArrayList<>();

    @Override
    public final String getName() {
        return "aicompose.tones";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.tones = Vector.deserialize(inputSerializedData, new ddd((byte) 16), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1822232318);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.tones);
        Vector.serialize(outputSerializedData, this.users);
    }
}
