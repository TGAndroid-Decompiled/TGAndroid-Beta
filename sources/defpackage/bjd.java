package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class bjd extends TLMethod {
    public String caption;
    public ArrayList<TLRPC.MessageEntity> entities;
    private int flags;
    public Boolean messages_enabled;
    public boolean noforwards;
    public TLRPC.InputPeer peer;
    public boolean pinned;
    public ArrayList<TLRPC.InputPrivacyRule> privacy_rules;
    public long random_id;
    public boolean rtmp_stream;
    public Long send_paid_messages_stars;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.startLive";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        outputSerializedData.writeInt32(-798372642);
        int flag = TLObject.setFlag(this.flags, 4, this.pinned);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.noforwards);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.rtmp_stream);
        this.flags = flag3;
        boolean z4 = false;
        if (this.caption != null) {
            z = true;
        } else {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 1, z);
        this.flags = flag4;
        if (this.entities != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 2, z2);
        this.flags = flag5;
        if (this.messages_enabled != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag6 = TLObject.setFlag(flag5, 64, z3);
        this.flags = flag6;
        if (this.send_paid_messages_stars != null) {
            z4 = true;
        }
        int flag7 = TLObject.setFlag(flag6, 128, z4);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.caption);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        Vector.serialize(outputSerializedData, this.privacy_rules);
        outputSerializedData.writeInt64(this.random_id);
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeBool(this.messages_enabled.booleanValue());
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars.longValue());
        }
    }
}
