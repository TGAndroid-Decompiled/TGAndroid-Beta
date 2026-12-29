package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class rgc extends qgc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.wallpaper = m4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
