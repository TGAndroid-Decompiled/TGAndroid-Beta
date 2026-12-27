package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class e5d extends TLMethod {
    public boolean allow_paid_floodskip;
    public long allow_paid_stars;
    public boolean background;
    public boolean drop_author;
    public boolean drop_media_captions;
    public long effect;
    public int flags;
    public boolean from_ephemeral;
    public TLRPC.InputPeer from_peer;
    public boolean noforwards;
    public q4c quick_reply_shortcut;
    public TLRPC.InputReplyTo reply_to;
    public int schedule_date;
    public int schedule_repeat_period;
    public TLRPC.InputPeer send_as;
    public boolean silent;
    public TLRPC.SuggestedPost suggested_post;
    public TLRPC.InputPeer to_peer;
    public int top_msg_id;
    public int video_timestamp;
    public boolean with_my_score;
    public ArrayList<Integer> id = new ArrayList<>();
    public ArrayList<Long> random_id = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.forwardMessages";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        outputSerializedData.writeInt32(326126204);
        int flag = TLObject.setFlag(this.flags, 32, this.silent);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.background);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 256, this.with_my_score);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2048, this.drop_author);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4096, this.drop_media_captions);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 16384, this.noforwards);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 524288, this.allow_paid_floodskip);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 33554432, this.from_ephemeral);
        this.flags = flag8;
        boolean z4 = false;
        if (this.reply_to != null) {
            z = true;
        } else {
            z = false;
        }
        int flag9 = TLObject.setFlag(flag8, 4194304, z);
        this.flags = flag9;
        if (this.send_as != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag10 = TLObject.setFlag(flag9, 8192, z2);
        this.flags = flag10;
        if (this.quick_reply_shortcut != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag11 = TLObject.setFlag(flag10, 131072, z3);
        this.flags = flag11;
        if (this.suggested_post != null) {
            z4 = true;
        }
        int flag12 = TLObject.setFlag(flag11, 8388608, z4);
        this.flags = flag12;
        outputSerializedData.writeInt32(flag12);
        this.from_peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
        Vector.serializeLong(outputSerializedData, this.random_id);
        this.to_peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.schedule_date);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            outputSerializedData.writeInt32(this.schedule_repeat_period);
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
        if (TLObject.hasFlag(this.flags, 1048576)) {
            outputSerializedData.writeInt32(this.video_timestamp);
        }
        if (TLObject.hasFlag(this.flags, 2097152)) {
            outputSerializedData.writeInt64(this.allow_paid_stars);
        }
        if (TLObject.hasFlag(this.flags, 8388608)) {
            this.suggested_post.serializeToStream(outputSerializedData);
        }
    }
}
