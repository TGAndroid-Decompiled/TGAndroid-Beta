package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class bqb extends TLObject {
    public boolean audio_preload_next;
    public boolean disabled;
    public long file_size_max;
    private int flags;
    public int large_queue_active_operations_max;
    public boolean phonecalls_less_data;
    public int photo_size_max;
    public int small_queue_active_operations_max;
    public boolean stories_preload;
    public boolean video_preload_large;
    public long video_size_max;
    public int video_upload_maxbitrate;

    public static bqb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1163561432 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (bqb) TLObject.TLdeserialize("autoDownloadSettings", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "autoDownloadSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.disabled = TLObject.hasFlag(readInt32, 1);
        this.video_preload_large = TLObject.hasFlag(this.flags, 2);
        this.audio_preload_next = TLObject.hasFlag(this.flags, 4);
        this.phonecalls_less_data = TLObject.hasFlag(this.flags, 8);
        this.stories_preload = TLObject.hasFlag(this.flags, 16);
        this.photo_size_max = inputSerializedData.readInt32(z);
        this.video_size_max = inputSerializedData.readInt64(z);
        this.file_size_max = inputSerializedData.readInt64(z);
        this.video_upload_maxbitrate = inputSerializedData.readInt32(z);
        this.small_queue_active_operations_max = inputSerializedData.readInt32(z);
        this.large_queue_active_operations_max = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1163561432);
        int flag = TLObject.setFlag(this.flags, 1, this.disabled);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.video_preload_large);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.audio_preload_next);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.phonecalls_less_data);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.stories_preload);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt32(this.photo_size_max);
        outputSerializedData.writeInt64(this.video_size_max);
        outputSerializedData.writeInt64(this.file_size_max);
        outputSerializedData.writeInt32(this.video_upload_maxbitrate);
        outputSerializedData.writeInt32(this.small_queue_active_operations_max);
        outputSerializedData.writeInt32(this.large_queue_active_operations_max);
    }
}
