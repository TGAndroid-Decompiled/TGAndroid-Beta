package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ouc extends TLObject {
    public int active_until_date;
    public int cooldown_until_date;
    public int flags;

    public static ouc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1898850301 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (ouc) TLObject.TLdeserialize("storiesStealthMode", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "storiesStealthMode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.active_until_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.cooldown_until_date = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1898850301);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.active_until_date);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.cooldown_until_date);
        }
    }
}
