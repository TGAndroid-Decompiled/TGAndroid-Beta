package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class k1c extends TLObject {
    public static final int a = 0;
    public int color;
    public String name;

    @Override
    public final String getName() {
        return "attachMenuBotIconColor";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.name = inputSerializedData.readString(z);
        this.color = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1165423600);
        outputSerializedData.writeString(this.name);
        outputSerializedData.writeInt32(this.color);
    }
}
