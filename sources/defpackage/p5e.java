package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class p5e extends TLMethod {
    public boolean emojis;
    public String emoticon;
    private int flags;
    public long hash;
    public ArrayList<String> lang_code;
    public int limit;
    public int offset;
    public String q;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2100698480) {
            if (i != 1611711796) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.stickers = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (yed) TLObject.TLdeserialize("messages.FoundStickers", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.searchStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(699516522);
        int flag = TLObject.setFlag(this.flags, 1, this.emojis);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.q);
        outputSerializedData.writeString(this.emoticon);
        Vector.serializeString(outputSerializedData, this.lang_code);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
