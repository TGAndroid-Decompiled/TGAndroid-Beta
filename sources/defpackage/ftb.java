package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class ftb extends dtb {
    public fwc gift;
    public ArrayList<d1d> theme_settings;

    @Override
    public final String getName() {
        return "chatThemeUniqueGift";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.theme_settings = Vector.deserialize(inputSerializedData, new nkb((byte) 7), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(878246344);
        this.gift.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.theme_settings);
    }
}
