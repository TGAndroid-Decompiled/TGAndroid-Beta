package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class s3c extends TLObject {
    public int active_time_in_view_ms;
    public int event_time;
    public int flags;
    public int height_to_viewport_ratio_permille;
    public int msg_id;
    public long recommendation_id;
    public int recommendation_rank;
    public String recommendation_role;
    public int seen_range_ratio_permille;
    public String surface;
    public int time_in_view_ms;
    public long view_id;

    @Override
    public final String getName() {
        return "inputMessageReadMetric";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.msg_id = inputSerializedData.readInt32(z);
        this.view_id = inputSerializedData.readInt64(z);
        this.time_in_view_ms = inputSerializedData.readInt32(z);
        this.active_time_in_view_ms = inputSerializedData.readInt32(z);
        this.height_to_viewport_ratio_permille = inputSerializedData.readInt32(z);
        this.seen_range_ratio_permille = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.recommendation_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.recommendation_rank = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.recommendation_role = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.surface = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.event_time = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-359676915);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt64(this.view_id);
        outputSerializedData.writeInt32(this.time_in_view_ms);
        outputSerializedData.writeInt32(this.active_time_in_view_ms);
        outputSerializedData.writeInt32(this.height_to_viewport_ratio_permille);
        outputSerializedData.writeInt32(this.seen_range_ratio_permille);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.recommendation_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.recommendation_rank);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.recommendation_role);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.surface);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.event_time);
        }
    }
}
