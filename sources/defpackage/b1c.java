package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class b1c extends y0c {
    public int folder_id;

    @Override
    public final String getName() {
        return "inputDialogPeerFolder";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.folder_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1684014375);
        outputSerializedData.writeInt32(this.folder_id);
    }
}
