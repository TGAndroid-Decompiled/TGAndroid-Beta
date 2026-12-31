package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class pgc extends ogc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.webpage = tcd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
