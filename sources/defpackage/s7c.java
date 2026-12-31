package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class s7c extends TLObject {
    public int accent_color;
    public dlb base_theme;
    public int flags;
    public ArrayList<Integer> message_colors;
    public boolean message_colors_animated;
    public int outbox_accent_color;
    public d8c wallpaper;
    public jbd wallpaper_settings;

    @Override
    public final String getName() {
        return "inputThemeSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.message_colors_animated = TLObject.hasFlag(readInt32, 4);
        this.base_theme = dlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.accent_color = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.outbox_accent_color = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.message_colors = Vector.deserializeInt(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (readInt322 != -1770371538) {
                if (readInt322 != -433014407) {
                    if (readInt322 != 1913199744) {
                        tLObject = null;
                    } else {
                        tLObject = new TLObject();
                    }
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLObject();
            }
            this.wallpaper = (d8c) TLObject.TLdeserialize("InputWallPaper", tLObject, inputSerializedData, readInt322, z);
            this.wallpaper_settings = jbd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1881255857);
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
            this.wallpaper_settings.serializeToStream(outputSerializedData);
        }
    }
}
