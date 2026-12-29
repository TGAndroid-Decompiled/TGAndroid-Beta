package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class kqc extends TLObject {
    public static final int a = 0;
    private int flags;
    public ukc peer;
    public boolean premium_required;

    @Override
    public final String getName() {
        return "sendAsPeer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.premium_required = TLObject.hasFlag(readInt32, 1);
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1206095820);
        int flag = TLObject.setFlag(this.flags, 1, this.premium_required);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
    }
}
