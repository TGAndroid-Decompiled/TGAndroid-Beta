package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class dmc extends cmc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
