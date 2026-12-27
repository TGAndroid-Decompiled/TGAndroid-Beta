package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class vhd extends TLMethod {
    public boolean emojis;
    private int flags;
    public boolean masks;
    public String short_name;
    public String software;
    public ArrayList<TLRPC.TL_inputStickerSetItem> stickers = new ArrayList<>();
    public boolean text_color;
    public TLRPC.InputDocument thumb;
    public String title;
    public TLRPC.InputUser user_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_StickerSet.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stickers.createStickerSet";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1876841625);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.masks);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.emojis);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 64, this.text_color);
        this.flags = flag3;
        if (this.thumb != null) {
            z = true;
        } else {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 4, z);
        this.flags = flag4;
        if (this.software == null) {
            z2 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 8, z2);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.short_name);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.thumb.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.stickers);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.software);
        }
    }
}
