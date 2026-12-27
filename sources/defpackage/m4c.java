package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m4c extends TLObject {
    public static final int a = 0;
    public int folder_id;
    public TLRPC.InputPeer peer;

    @Override
    public final String getName() {
        return "inputFolderPeer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = TLRPC.InputPeer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.folder_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-70073706);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.folder_id);
    }
}
