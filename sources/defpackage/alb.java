package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class alb extends TLObject {
    public static final int a = 0;
    public long effect_animation_id;
    public long effect_sticker_id;
    public String emoticon;
    public int flags;
    public long id;
    public boolean premium_required;
    public long static_icon_id;

    @Override
    public final String getName() {
        return "availableEffect";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.premium_required = TLObject.hasFlag(readInt32, 4);
        this.id = inputSerializedData.readInt64(z);
        this.emoticon = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.static_icon_id = inputSerializedData.readInt64(z);
        }
        this.effect_sticker_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.effect_animation_id = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1815879042);
        int flag = TLObject.setFlag(this.flags, 4, this.premium_required);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeString(this.emoticon);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.static_icon_id);
        }
        outputSerializedData.writeInt64(this.effect_sticker_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.effect_animation_id);
        }
    }
}
