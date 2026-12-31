package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ufc extends rfc {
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
            this.alt_documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }
        lvd.a(this);
    }
}
