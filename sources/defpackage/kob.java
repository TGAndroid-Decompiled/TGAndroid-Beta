package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class kob extends tnb {
    public ibd new_value;
    public ibd prev_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeWallpaper";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_value = ibd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_value = ibd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(834362706);
        this.prev_value.serializeToStream(outputSerializedData);
        this.new_value.serializeToStream(outputSerializedData);
    }
}
