package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class imc extends hmc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 4;
        this.num = inputSerializedData.readString(z);
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
