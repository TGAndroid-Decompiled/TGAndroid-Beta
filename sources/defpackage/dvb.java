package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class dvb extends avb {
    public int folder_id;

    @Override
    public final String getName() {
        return "dialogPeerFolder";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.folder_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1363483106);
        outputSerializedData.writeInt32(this.folder_id);
    }
}
