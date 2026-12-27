package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class f9c extends TLObject {
    public int center_color;
    public int edge_color;
    public int text_color;

    @Override
    public final String getName() {
        return "starGiftBackground";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.center_color = inputSerializedData.readInt32(z);
        this.edge_color = inputSerializedData.readInt32(z);
        this.text_color = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1342872680);
        outputSerializedData.writeInt32(this.center_color);
        outputSerializedData.writeInt32(this.edge_color);
        outputSerializedData.writeInt32(this.text_color);
    }
}
