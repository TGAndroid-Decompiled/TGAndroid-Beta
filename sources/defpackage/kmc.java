package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class kmc extends jmc {
    public static final int constructor = -1166298786;

    @Override
    public String getName() {
        return "pollResults";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.min = TLObject.hasFlag(readInt32, 1);
        this.has_unread_votes = TLObject.hasFlag(this.flags, 64);
        this.can_view_stats = TLObject.hasFlag(this.flags, 128);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.results = Vector.deserialize(inputSerializedData, new nfe((byte) 25), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.total_voters = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.recent_voters = Vector.deserialize(inputSerializedData, new r67((byte) 26), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.solution = inputSerializedData.readString(z);
            this.solution_entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.solution_media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1166298786);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.min);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.has_unread_votes);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.can_view_stats);
        this.flags = flag3;
        if (this.solution_media == null) {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 32, z);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.results);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.total_voters);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.recent_voters);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.solution);
            Vector.serialize(outputSerializedData, this.solution_entities);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.solution_media.serializeToStream(outputSerializedData);
        }
    }
}
