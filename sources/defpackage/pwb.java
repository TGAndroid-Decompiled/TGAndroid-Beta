package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
public final class pwb extends mwb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt32(z);
        this.participants = Vector.deserialize(inputSerializedData, new wbe((byte) 7), z);
        this.version = inputSerializedData.readInt32(z);
    }
}
