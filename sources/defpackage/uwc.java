package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class uwc extends twc {
    public final byte a;

    public uwc(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                return;
            default:
                this.backdrop_id = 0;
                return;
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.name = inputSerializedData.readString(z);
                this.center_color = inputSerializedData.readInt32(z);
                this.edge_color = inputSerializedData.readInt32(z);
                this.pattern_color = inputSerializedData.readInt32(z);
                this.text_color = inputSerializedData.readInt32(z);
                int readInt32 = inputSerializedData.readInt32(z);
                ?? tLObject = new TLObject();
                tLObject.permille = readInt32;
                this.rarity = tLObject;
                return;
            default:
                this.name = inputSerializedData.readString(z);
                this.backdrop_id = inputSerializedData.readInt32(z);
                this.center_color = inputSerializedData.readInt32(z);
                this.edge_color = inputSerializedData.readInt32(z);
                this.pattern_color = inputSerializedData.readInt32(z);
                this.text_color = inputSerializedData.readInt32(z);
                int readInt322 = inputSerializedData.readInt32(z);
                ?? tLObject2 = new TLObject();
                tLObject2.permille = readInt322;
                this.rarity = tLObject2;
                return;
        }
    }
}
