package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class aub extends ztb {
    public final byte a;

    public aub(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.id = inputSerializedData.readInt32(z);
                this.title = inputSerializedData.readString(z);
                return;
            default:
                this.id = inputSerializedData.readInt32(z);
                this.title = inputSerializedData.readString(z);
                inputSerializedData.readInt32(z);
                return;
        }
    }
}
