package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class f0d extends e0d {
    @Override
    public final String getName() {
        return "storyItem";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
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
        if (TLObject.hasFlag(this.flags, 2097152)) {
            this.sent_paid_reaction_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            this.sent_paid_reaction_privacy = pmc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-487799091);
        int flag = TLObject.setFlag(this.flags, 32, this.pinned);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 512, this.min);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 4096, this.contacts);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 8192, this.selected_contacts);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 65536, this.out);
        this.flags = flag9;
        boolean z2 = false;
        if (this.albums != null) {
            z = true;
        } else {
            z = false;
        }
        int flag10 = TLObject.setFlag(flag9, 524288, z);
        this.flags = flag10;
        if (this.sent_paid_reaction_privacy != null) {
            z2 = true;
        }
        int flag11 = TLObject.setFlag(flag10, 4194304, z2);
        this.flags = flag11;
        outputSerializedData.writeInt32(flag11);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.fwd_from.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.expire_date);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.caption);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        this.media.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 16384)) {
            Vector.serialize(outputSerializedData, this.media_areas);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.privacy);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.views.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.sent_reaction.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            Vector.serializeInt(outputSerializedData, this.albums);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            this.music.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2097152)) {
            outputSerializedData.writeInt32(this.sent_paid_reaction_count);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            this.sent_paid_reaction_privacy.serializeToStream(outputSerializedData);
        }
    }
}
