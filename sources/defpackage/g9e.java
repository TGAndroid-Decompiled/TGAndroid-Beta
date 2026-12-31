package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class g9e extends TLMethod {
    public boolean emojis;
    private int flags;
    public int limit;
    public boolean masks;
    public long offset_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1338747336 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.sets = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (bld) TLObject.TLdeserialize("messages.archivedStickers", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getArchivedStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1475442322);
        int flag = TLObject.setFlag(this.flags, 1, this.masks);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.emojis);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.offset_id);
        outputSerializedData.writeInt32(this.limit);
    }
}
