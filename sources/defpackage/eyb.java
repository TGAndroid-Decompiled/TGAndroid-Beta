package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class eyb extends TLObject {
    public static final int a = 0;
    public int folder_id;
    public bnc peer;

    @Override
    public final String getName() {
        return "folderPeer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.folder_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-373643672);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.folder_id);
    }
}
