package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class n0d extends f0d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-6291457);
        this.flags = readInt32;
        this.pinned = TLObject.hasFlag(readInt32, 32);
        this.isPublic = TLObject.hasFlag(this.flags, 128);
        this.close_friends = TLObject.hasFlag(this.flags, 256);
        this.min = TLObject.hasFlag(this.flags, 512);
        this.noforwards = TLObject.hasFlag(this.flags, 1024);
        this.edited = TLObject.hasFlag(this.flags, 2048);
        this.contacts = TLObject.hasFlag(this.flags, 4096);
        this.selected_contacts = TLObject.hasFlag(this.flags, 8192);
        this.out = TLObject.hasFlag(this.flags, 65536);
        this.id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.fwd_from = d0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.expire_date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.caption = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
        this.media = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.media_areas = Vector.deserialize(inputSerializedData, new zgc((byte) 18), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.privacy = Vector.deserialize(inputSerializedData, new zgc((byte) 19), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.views = x0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.sent_reaction = qqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            this.albums = Vector.deserializeInt(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            this.music = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
