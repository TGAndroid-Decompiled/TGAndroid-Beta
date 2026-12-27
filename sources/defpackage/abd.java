package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class abd extends TLMethod {
    public boolean allow_paid_floodskip;
    public long allow_paid_stars;
    public boolean background;
    public boolean clear_draft;
    public long effect;
    public int flags;
    public boolean invert_media;
    public ArrayList<TLRPC.TL_inputSingleMedia> multi_media = new ArrayList<>();
    public boolean noforwards;
    public TLRPC.InputPeer peer;
    public q4c quick_reply_shortcut;
    public TLRPC.InputReplyTo reply_to;
    public int schedule_date;
    public TLRPC.InputPeer send_as;
    public boolean silent;
    public boolean update_stickersets_order;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.sendMultiMedia";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(469278068);
        int flag = TLObject.setFlag(this.flags, 32, this.silent);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.background);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.clear_draft);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16384, this.noforwards);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32768, this.update_stickersets_order);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 65536, this.invert_media);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 524288, this.allow_paid_floodskip);
        this.flags = flag7;
        boolean z3 = false;
        if (this.reply_to != null) {
            z = true;
        } else {
            z = false;
        }
        int flag8 = TLObject.setFlag(flag7, 1, z);
        this.flags = flag8;
        if (this.send_as != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag9 = TLObject.setFlag(flag8, 8192, z2);
        this.flags = flag9;
        if (this.quick_reply_shortcut != null) {
            z3 = true;
        }
        int flag10 = TLObject.setFlag(flag9, 131072, z3);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.multi_media);
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.schedule_date);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.send_as.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.quick_reply_shortcut.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            outputSerializedData.writeInt64(this.effect);
        }
        if (TLObject.hasFlag(this.flags, 2097152)) {
            outputSerializedData.writeInt64(this.allow_paid_stars);
        }
    }
}
