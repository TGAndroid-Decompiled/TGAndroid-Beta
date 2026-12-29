package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class jsc extends xrc {
    public static final int constructor = -1624963868;
    public int backdrop_id;
    public int center_color;
    public int edge_color;
    public int pattern_color;
    public int text_color;

    @Override
    public String getName() {
        return "starGiftAttributeBackdrop";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.name = inputSerializedData.readString(z);
        this.backdrop_id = inputSerializedData.readInt32(z);
        this.center_color = inputSerializedData.readInt32(z);
        this.edge_color = inputSerializedData.readInt32(z);
        this.pattern_color = inputSerializedData.readInt32(z);
        this.text_color = inputSerializedData.readInt32(z);
        this.rarity = dsc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1624963868);
        outputSerializedData.writeString(this.name);
        outputSerializedData.writeInt32(this.backdrop_id);
        outputSerializedData.writeInt32(this.center_color);
        outputSerializedData.writeInt32(this.edge_color);
        outputSerializedData.writeInt32(this.pattern_color);
        outputSerializedData.writeInt32(this.text_color);
        this.rarity.serializeToStream(outputSerializedData);
    }
}
