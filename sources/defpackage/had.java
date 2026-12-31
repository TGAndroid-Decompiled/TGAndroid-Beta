package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class had extends ead {
    public final byte a;

    public had(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-2113929217);
                this.flags = readInt32;
                this.self = TLObject.hasFlag(readInt32, 1024);
                this.contact = TLObject.hasFlag(this.flags, 2048);
                this.mutual_contact = TLObject.hasFlag(this.flags, 4096);
                this.deleted = TLObject.hasFlag(this.flags, 8192);
                this.bot = TLObject.hasFlag(this.flags, 16384);
                this.bot_chat_history = TLObject.hasFlag(this.flags, 32768);
                this.bot_nochats = TLObject.hasFlag(this.flags, 65536);
                this.verified = TLObject.hasFlag(this.flags, 131072);
                this.restricted = TLObject.hasFlag(this.flags, 262144);
                this.min = TLObject.hasFlag(this.flags, 1048576);
                this.bot_inline_geo = TLObject.hasFlag(this.flags, 2097152);
                this.support = TLObject.hasFlag(this.flags, 8388608);
                this.scam = TLObject.hasFlag(this.flags, 16777216);
                this.id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.access_hash = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.first_name = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.last_name = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.username = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.phone = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16384)) {
                    this.bot_info_version = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 262144)) {
                    inputSerializedData.readString(z);
                    this.restriction_reason = new ArrayList<>();
                }
                if (TLObject.hasFlag(this.flags, 524288)) {
                    this.bot_inline_placeholder = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4194304)) {
                    this.lang_code = inputSerializedData.readString(z);
                    return;
                }
                return;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-2147221505);
                this.flags = readInt322;
                this.self = TLObject.hasFlag(readInt322, 1024);
                this.contact = TLObject.hasFlag(this.flags, 2048);
                this.mutual_contact = TLObject.hasFlag(this.flags, 4096);
                this.deleted = TLObject.hasFlag(this.flags, 8192);
                this.bot = TLObject.hasFlag(this.flags, 16384);
                this.bot_chat_history = TLObject.hasFlag(this.flags, 32768);
                this.bot_nochats = TLObject.hasFlag(this.flags, 65536);
                this.verified = TLObject.hasFlag(this.flags, 131072);
                this.id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.access_hash = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.first_name = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.last_name = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.username = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.phone = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16384)) {
                    this.bot_info_version = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            default:
                int readInt323 = inputSerializedData.readInt32(z) & (-2143289345);
                this.flags = readInt323;
                this.self = TLObject.hasFlag(readInt323, 1024);
                this.contact = TLObject.hasFlag(this.flags, 2048);
                this.mutual_contact = TLObject.hasFlag(this.flags, 4096);
                this.deleted = TLObject.hasFlag(this.flags, 8192);
                this.bot = TLObject.hasFlag(this.flags, 16384);
                this.bot_chat_history = TLObject.hasFlag(this.flags, 32768);
                this.bot_nochats = TLObject.hasFlag(this.flags, 65536);
                this.verified = TLObject.hasFlag(this.flags, 131072);
                this.restricted = TLObject.hasFlag(this.flags, 262144);
                this.min = TLObject.hasFlag(this.flags, 1048576);
                this.bot_inline_geo = TLObject.hasFlag(this.flags, 2097152);
                this.id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.access_hash = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.first_name = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.last_name = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.username = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.phone = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16384)) {
                    this.bot_info_version = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 262144)) {
                    inputSerializedData.readString(z);
                    this.restriction_reason = new ArrayList<>();
                }
                if (TLObject.hasFlag(this.flags, 524288)) {
                    this.bot_inline_placeholder = inputSerializedData.readString(z);
                    return;
                }
                return;
        }
    }
}
