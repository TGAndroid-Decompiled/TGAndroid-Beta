package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class isc extends hsc {
    public static final int constructor = -94849324;

    @Override
    public String getName() {
        return "themeSettings";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.message_colors_animated = TLObject.hasFlag(readInt32, 4);
        this.base_theme = fqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.accent_color = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.outbox_accent_color = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.message_colors = Vector.deserializeInt(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wallpaper = s1d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-94849324);
        int flag = TLObject.setFlag(this.flags, 4, this.message_colors_animated);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.base_theme.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.accent_color);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.outbox_accent_color);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.message_colors);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wallpaper.serializeToStream(outputSerializedData);
        }
    }
}
