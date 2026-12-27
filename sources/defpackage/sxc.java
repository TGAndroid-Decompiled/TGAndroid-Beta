package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sxc extends TLMethod {
    public String about;
    public TLRPC.InputUser bot;
    public String description;
    public TLRPC.InputDocument description_document;
    public TLRPC.InputPhoto description_photo;
    private int flags;
    public String lang_code;
    public String name;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "bots.setBotInfo";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        outputSerializedData.writeInt32(-1193502914);
        int i = this.flags;
        boolean z6 = false;
        if (this.bot != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 4, z);
        this.flags = flag;
        if (this.name != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag2 = TLObject.setFlag(flag, 8, z2);
        this.flags = flag2;
        if (this.about != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 1, z3);
        this.flags = flag3;
        if (this.description != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 2, z4);
        this.flags = flag4;
        if (this.description_photo != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 16, z5);
        this.flags = flag5;
        if (this.description_document != null) {
            z6 = true;
        }
        int flag6 = TLObject.setFlag(flag5, 32, z6);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.bot.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.lang_code);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.name);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.about);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.description_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.description_document.serializeToStream(outputSerializedData);
        }
    }
}
