package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class h9c extends TLObject {
    public boolean bg_danger;
    public boolean bg_primary;
    public boolean bg_success;
    private int flags;
    public long icon;

    public static h9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1339896880 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (h9c) TLObject.TLdeserialize("keyboardButtonStyle", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "keyboardButtonStyle";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.bg_primary = TLObject.hasFlag(readInt32, 1);
        this.bg_danger = TLObject.hasFlag(this.flags, 2);
        this.bg_success = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.icon = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1339896880);
        int flag = TLObject.setFlag(this.flags, 1, this.bg_primary);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.bg_danger);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.bg_success);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.icon);
        }
    }
}
