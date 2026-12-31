package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class qbe extends TLMethod {
    public boolean attached;
    private int flags;
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1999405994) {
            if (i != 186120336) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.packs = new ArrayList<>();
            tLObject2.stickers = new ArrayList<>();
            tLObject2.dates = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (hod) TLObject.TLdeserialize("messages.RecentStickers", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getRecentStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1649852357);
        int flag = TLObject.setFlag(this.flags, 1, this.attached);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.hash);
    }
}
