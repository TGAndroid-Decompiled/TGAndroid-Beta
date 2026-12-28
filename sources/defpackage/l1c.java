package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class l1c extends j1c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-3145729);
        this.flags = readInt32;
        this.join_muted = TLObject.hasFlag(readInt32, 2);
        this.can_change_join_muted = TLObject.hasFlag(this.flags, 4);
        this.join_date_asc = TLObject.hasFlag(this.flags, 64);
        this.schedule_start_subscribed = TLObject.hasFlag(this.flags, 256);
        this.can_start_video = TLObject.hasFlag(this.flags, 512);
        this.record_video_active = TLObject.hasFlag(this.flags, 2048);
        this.rtmp_stream = TLObject.hasFlag(this.flags, 4096);
        this.listeners_hidden = TLObject.hasFlag(this.flags, 8192);
        this.conference = TLObject.hasFlag(this.flags, 16384);
        this.creator = TLObject.hasFlag(this.flags, 32768);
        this.messages_enabled = TLObject.hasFlag(this.flags, 131072);
        this.can_change_messages_enabled = TLObject.hasFlag(this.flags, 262144);
        this.min = TLObject.hasFlag(this.flags, 524288);
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.participants_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.stream_dc_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.record_start_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.schedule_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.unmuted_video_count = inputSerializedData.readInt32(z);
        }
        this.unmuted_video_limit = inputSerializedData.readInt32(z);
        this.version = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.invite_link = inputSerializedData.readString(z);
        }
    }
}
