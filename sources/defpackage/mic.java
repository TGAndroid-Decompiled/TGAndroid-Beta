package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class mic extends lic {
    public final byte a;

    public mic(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-4192257);
                this.flags = readInt32;
                this.report_spam = TLObject.hasFlag(readInt32, 1);
                this.add_contact = TLObject.hasFlag(this.flags, 2);
                this.block_contact = TLObject.hasFlag(this.flags, 4);
                this.share_contact = TLObject.hasFlag(this.flags, 8);
                this.need_contacts_exception = TLObject.hasFlag(this.flags, 16);
                this.report_geo = TLObject.hasFlag(this.flags, 32);
                this.autoarchived = TLObject.hasFlag(this.flags, 128);
                this.invite_members = TLObject.hasFlag(this.flags, 256);
                this.request_chat_broadcast = TLObject.hasFlag(this.flags, 1024);
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.geo_distance = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 512)) {
                    this.request_chat_title = inputSerializedData.readString(z);
                    this.request_chat_date = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-4177921);
                this.flags = readInt322;
                this.report_spam = TLObject.hasFlag(readInt322, 1);
                this.add_contact = TLObject.hasFlag(this.flags, 2);
                this.block_contact = TLObject.hasFlag(this.flags, 4);
                this.share_contact = TLObject.hasFlag(this.flags, 8);
                this.need_contacts_exception = TLObject.hasFlag(this.flags, 16);
                this.report_geo = TLObject.hasFlag(this.flags, 32);
                this.autoarchived = TLObject.hasFlag(this.flags, 128);
                this.invite_members = TLObject.hasFlag(this.flags, 256);
                this.request_chat_broadcast = TLObject.hasFlag(this.flags, 1024);
                this.business_bot_paused = TLObject.hasFlag(this.flags, 2048);
                this.business_bot_can_reply = TLObject.hasFlag(this.flags, 4096);
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.geo_distance = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 512)) {
                    this.request_chat_title = inputSerializedData.readString(z);
                    this.request_chat_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8192)) {
                    this.business_bot_id = inputSerializedData.readInt64(z);
                    this.business_bot_manage_url = inputSerializedData.readString(z);
                    return;
                }
                return;
            default:
                int readInt323 = inputSerializedData.readInt32(z) & (-3670017);
                this.flags = readInt323;
                this.report_spam = TLObject.hasFlag(readInt323, 1);
                this.add_contact = TLObject.hasFlag(this.flags, 2);
                this.block_contact = TLObject.hasFlag(this.flags, 4);
                this.share_contact = TLObject.hasFlag(this.flags, 8);
                this.need_contacts_exception = TLObject.hasFlag(this.flags, 16);
                this.report_geo = TLObject.hasFlag(this.flags, 32);
                this.autoarchived = TLObject.hasFlag(this.flags, 128);
                this.invite_members = TLObject.hasFlag(this.flags, 256);
                this.request_chat_broadcast = TLObject.hasFlag(this.flags, 1024);
                this.business_bot_paused = TLObject.hasFlag(this.flags, 2048);
                this.business_bot_can_reply = TLObject.hasFlag(this.flags, 4096);
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.geo_distance = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 512)) {
                    this.request_chat_title = inputSerializedData.readString(z);
                    this.request_chat_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8192)) {
                    this.business_bot_id = inputSerializedData.readInt64(z);
                    this.business_bot_manage_url = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 16384)) {
                    this.charge_paid_message_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 32768)) {
                    this.registration_month = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 65536)) {
                    this.phone_country = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 131072)) {
                    this.name_change_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 262144)) {
                    this.photo_change_date = inputSerializedData.readInt32(z);
                    return;
                }
                return;
        }
    }
}
