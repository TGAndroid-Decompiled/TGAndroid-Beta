package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rzb extends bxb {
    @Override
    public final String getName() {
        return "community";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.creator = TLObject.hasFlag(readInt32, 1);
        this.left = TLObject.hasFlag(this.flags, 4);
        this.min = TLObject.hasFlag(this.flags, 4096);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.collapsed_in_dialogs = TLObject.hasFlag(readInt322, 1048576);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.access_hash = inputSerializedData.readInt64(z);
        }
        this.title = inputSerializedData.readString(z);
        this.photo = TLRPC.ChatPhoto.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1710221652);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.creator);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.left);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4096, this.min);
        this.flags = flag3;
        if (this.admin_rights != null) {
            z = true;
        } else {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 16384, z);
        this.flags = flag4;
        if (this.default_banned_rights == null) {
            z2 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 262144, z2);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        int flag6 = TLObject.setFlag(this.flags2, 1048576, this.collapsed_in_dialogs);
        this.flags2 = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, 8192)) {
            outputSerializedData.writeInt64(this.access_hash);
        }
        outputSerializedData.writeString(this.title);
        this.photo.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights.serializeToStream(outputSerializedData);
        }
    }
}
