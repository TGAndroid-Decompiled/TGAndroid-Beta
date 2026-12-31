package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ked extends TLObject {
    public ArrayList<tmc> passkeys;

    @Override
    public final String getName() {
        return "account.passkeys";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.passkeys = Vector.deserialize(inputSerializedData, new ddd((byte) 8), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-119494116);
        Vector.serialize(outputSerializedData, this.passkeys);
    }
}
