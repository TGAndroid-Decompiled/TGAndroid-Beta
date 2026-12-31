package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class o5e extends TLMethod {
    public boolean bots;
    public boolean broadcasts;
    private int flags;
    public int limit;
    public String q;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1290580579 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.my_results = new ArrayList<>();
            tLObject2.results = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (fid) TLObject.TLdeserialize("contacts.found", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.search";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(99978511);
        int flag = TLObject.setFlag(this.flags, 1, this.broadcasts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.bots);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.q);
        outputSerializedData.writeInt32(this.limit);
    }
}
