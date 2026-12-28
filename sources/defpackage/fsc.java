package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class fsc extends esc {
    public final byte a;

    public fsc(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags = inputSerializedData.readInt32(z) & (-31);
                this.views_count = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.recent_viewers = Vector.deserializeLong(inputSerializedData, z);
                    return;
                }
                return;
            default:
                int readInt32 = (inputSerializedData.readInt32(z) & (-13)) | 16;
                this.flags = readInt32;
                this.has_viewers = TLObject.hasFlag(readInt32, 2);
                this.views_count = inputSerializedData.readInt32(z);
                this.reactions_count = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.recent_viewers = Vector.deserializeLong(inputSerializedData, z);
                    return;
                }
                return;
        }
    }
}
