package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class cyc extends zsc {
    public l4d state;

    @Override
    public final String getName() {
        return "updateSimBindState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        if (102119109 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.state = (l4d) TLObject.TLdeserialize("account.simBindState", tLObject, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-978470203);
        this.state.serializeToStream(outputSerializedData);
    }
}
