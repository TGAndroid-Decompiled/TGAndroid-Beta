package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class ddc extends cdc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.wallpaper = ibd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
