package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_account;
public final class afc extends x9c {
    public TL_account.simBindState state;

    @Override
    public final String getName() {
        return "updateSimBindState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.state = TL_account.simBindState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-978470203);
        this.state.serializeToStream(outputSerializedData);
    }
}
