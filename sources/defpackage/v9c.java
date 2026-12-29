package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
public final class v9c extends u9c {
    public int flags;
    public boolean noautolink;
    public boolean rtl;
    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();
    public ArrayList<v8c> photos = new ArrayList<>();
    public ArrayList<y5c> documents = new ArrayList<>();
    public ArrayList<sbc> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "inputRichMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.rtl = TLObject.hasFlag(readInt32, 1);
        this.noautolink = TLObject.hasFlag(this.flags, 2);
        this.blocks = Vector.deserialize(inputSerializedData, new rfe((byte) 1), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photos = Vector.deserialize(inputSerializedData, new xrb((byte) 9), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.documents = Vector.deserialize(inputSerializedData, new nfe((byte) 14), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.users = Vector.deserialize(inputSerializedData, new xrb((byte) 8), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-456898052);
        int flag = TLObject.setFlag(this.flags, 1, this.rtl);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.noautolink);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.blocks);
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.photos);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.documents);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.users);
        }
    }
}
