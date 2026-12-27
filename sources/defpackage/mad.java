package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
public final class mad extends TLMethod {
    public long effect;
    public ArrayList<TLRPC.MessageEntity> entities;
    public int flags;
    public boolean invert_media;
    public TLRPC.InputMedia media;
    public String message;
    public boolean no_webpage;
    public TLRPC.InputPeer peer;
    public TLRPC.InputReplyTo reply_to;
    public TL_iv.TL_inputRichMessage rich_message;
    public TLRPC.SuggestedPost suggested_post;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.saveDraft";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        outputSerializedData.writeInt32(-1391484580);
        int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.invert_media);
        this.flags = flag2;
        boolean z5 = false;
        if (this.reply_to != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 16, z);
        this.flags = flag3;
        ArrayList<TLRPC.MessageEntity> arrayList = this.entities;
        if (arrayList != null && !arrayList.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z2);
        this.flags = flag4;
        if (this.media != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 32, z3);
        this.flags = flag5;
        if (this.suggested_post != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag6 = TLObject.setFlag(flag5, 256, z4);
        this.flags = flag6;
        if (this.rich_message != null) {
            z5 = true;
        }
        int flag7 = TLObject.setFlag(flag6, 512, z5);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt64(this.effect);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.suggested_post.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
    }
}
