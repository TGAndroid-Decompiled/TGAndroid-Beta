package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class uyb extends TLObject {
    public static final int a = 0;
    public boolean anonymous;
    private int flags;
    public boolean my;
    public bnc peer_id;
    public long stars;
    public boolean top;

    @Override
    public final String getName() {
        return "groupCallDonor";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.top = TLObject.hasFlag(readInt32, 1);
        this.my = TLObject.hasFlag(this.flags, 2);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.stars = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-297595771);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.top);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.my);
        this.flags = flag2;
        if (this.peer_id == null) {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 8, z);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer_id.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.stars);
    }
}
