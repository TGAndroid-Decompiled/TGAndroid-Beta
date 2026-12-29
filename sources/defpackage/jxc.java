package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class jxc extends rvc {
    private int flags;
    public int folder_id;
    public m0c peer;
    public boolean pinned;

    @Override
    public final String getName() {
        return "updateDialogPinned";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.pinned = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        this.peer = m0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1852826908);
        int flag = TLObject.setFlag(this.flags, 1, this.pinned);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        this.peer.serializeToStream(outputSerializedData);
    }
}
