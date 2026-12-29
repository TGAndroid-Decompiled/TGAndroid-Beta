package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class awd extends TLMethod {
    private int flags;
    public int limit;
    public boolean my_stories_from;
    public int offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        w9d w9dVar;
        if (i != -513392236) {
            if (i != 182326673) {
                w9dVar = null;
            } else {
                w9dVar = new w9d();
            }
        } else {
            w9dVar = new w9d();
        }
        return (w9d) TLObject.TLdeserialize("contacts.Blocked", w9dVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.getBlocked";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1702457472);
        int flag = TLObject.setFlag(this.flags, 1, this.my_stories_from);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
