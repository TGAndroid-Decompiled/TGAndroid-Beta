package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class spc extends rpc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.name = inputSerializedData.readString(z);
        this.backdrop_id = inputSerializedData.readInt32(z);
        this.center_color = inputSerializedData.readInt32(z);
        this.edge_color = inputSerializedData.readInt32(z);
        this.pattern_color = inputSerializedData.readInt32(z);
        this.text_color = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        ?? tLObject = new TLObject();
        tLObject.permille = readInt32;
        this.rarity = tLObject;
    }
}
