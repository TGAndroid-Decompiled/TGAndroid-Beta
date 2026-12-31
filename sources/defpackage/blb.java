package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class blb extends TLObject {
    public static final int a = 0;
    public TLRPC.Document activate_animation;
    public TLRPC.Document appear_animation;
    public TLRPC.Document around_animation;
    public TLRPC.Document center_icon;
    public TLRPC.Document effect_animation;
    private int flags;
    public boolean inactive;
    public int positionInList;
    public boolean premium;
    public String reaction;
    public TLRPC.Document select_animation;
    public TLRPC.Document static_icon;
    public String title;

    @Override
    public final String getName() {
        return "availableReaction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inactive = TLObject.hasFlag(readInt32, 1);
        this.premium = TLObject.hasFlag(this.flags, 4);
        this.reaction = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
        this.static_icon = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.appear_animation = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.select_animation = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.activate_animation = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.effect_animation = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.around_animation = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.center_icon = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1065882623);
        int flag = TLObject.setFlag(this.flags, 1, this.inactive);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.premium);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.reaction);
        outputSerializedData.writeString(this.title);
        this.static_icon.serializeToStream(outputSerializedData);
        this.appear_animation.serializeToStream(outputSerializedData);
        this.select_animation.serializeToStream(outputSerializedData);
        this.activate_animation.serializeToStream(outputSerializedData);
        this.effect_animation.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.around_animation.serializeToStream(outputSerializedData);
            this.center_icon.serializeToStream(outputSerializedData);
        }
    }
}
