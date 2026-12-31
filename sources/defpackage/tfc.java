package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tfc extends rfc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-1537);
        this.flags = readInt32;
        this.nopremium = TLObject.hasFlag(readInt32, 8);
        this.spoiler = TLObject.hasFlag(this.flags, 16);
        this.video = TLObject.hasFlag(this.flags, 64);
        this.round = TLObject.hasFlag(this.flags, 128);
        this.voice = TLObject.hasFlag(this.flags, 256);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            TLRPC.Document TLdeserialize = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            ArrayList<TLRPC.Document> arrayList = new ArrayList<>();
            arrayList.add(TLdeserialize);
            this.alt_documents = arrayList;
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }
        lvd.a(this);
    }
}
