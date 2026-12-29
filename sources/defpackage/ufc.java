package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ufc extends aec {
    public long new_creator_id;

    @Override
    public final String getName() {
        return "messageActionNewCreatorPending";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.new_creator_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1333866363);
        outputSerializedData.writeInt64(this.new_creator_id);
    }
}
