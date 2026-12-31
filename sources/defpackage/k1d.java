package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k1d extends g1d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-65);
        this.flags = readInt32;
        this.creator = TLObject.hasFlag(readInt32, 1);
        this.isDefault = TLObject.hasFlag(this.flags, 2);
        this.for_chat = TLObject.hasFlag(this.flags, 32);
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.slug = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            d1d TLdeserialize = d1d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            ArrayList<d1d> arrayList = new ArrayList<>();
            arrayList.add(TLdeserialize);
            this.settings = arrayList;
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.installs_count = inputSerializedData.readInt32(z);
        }
    }
}
