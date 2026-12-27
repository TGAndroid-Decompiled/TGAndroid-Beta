package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fhd extends TLMethod {
    public TLRPC.InputFile file;
    public int flags;
    public boolean save;
    public boolean suggest;
    public TLRPC.InputUser user_id;
    public TLRPC.InputFile video;
    public TLRPC.VideoSize video_emoji_markup;
    public double video_start_ts;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return lpc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "photos.uploadContactProfilePhoto";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(-515093903);
        int flag = TLObject.setFlag(this.flags, 8, this.suggest);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.save);
        this.flags = flag2;
        boolean z3 = false;
        if (this.file != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 1, z);
        this.flags = flag3;
        if (this.video != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 2, z2);
        this.flags = flag4;
        if (this.video_emoji_markup != null) {
            z3 = true;
        }
        int flag5 = TLObject.setFlag(flag4, 32, z3);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        this.user_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.file.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.video.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeDouble(this.video_start_ts);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.video_emoji_markup.serializeToStream(outputSerializedData);
        }
    }
}
