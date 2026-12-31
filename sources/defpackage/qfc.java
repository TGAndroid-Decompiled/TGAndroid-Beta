package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class qfc extends pfc {
    public final byte a;

    public qfc(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                return;
            default:
                this.emoticon = "";
                return;
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.value = inputSerializedData.readInt32(z);
                return;
            default:
                this.value = inputSerializedData.readInt32(z);
                this.emoticon = inputSerializedData.readString(z);
                return;
        }
    }
}
