package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public class szc extends rzc {
    public static final int constructor = 315061421;

    @Override
    public String getName() {
        return "userFull";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.blocked = TLObject.hasFlag(readInt32, 1);
        this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
        this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
        this.can_pin_message = TLObject.hasFlag(this.flags, 128);
        this.has_scheduled = TLObject.hasFlag(this.flags, 4096);
        this.video_calls_available = TLObject.hasFlag(this.flags, 8192);
        this.voice_messages_forbidden = TLObject.hasFlag(this.flags, 1048576);
        this.translations_disabled = TLObject.hasFlag(this.flags, 8388608);
        this.stories_pinned_available = TLObject.hasFlag(this.flags, 67108864);
        this.blocked_my_stories_from = TLObject.hasFlag(this.flags, 134217728);
        this.wallpaper_overridden = TLObject.hasFlag(this.flags, 268435456);
        this.contact_require_premium = TLObject.hasFlag(this.flags, 536870912);
        this.read_dates_private = TLObject.hasFlag(this.flags, 1073741824);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.sponsored_enabled = TLObject.hasFlag(readInt322, 128);
        this.can_view_revenue = TLObject.hasFlag(this.flags2, 512);
        this.bot_can_manage_emoji_status = TLObject.hasFlag(this.flags2, 1024);
        this.display_gifts_button = TLObject.hasFlag(this.flags2, 65536);
        this.noforwards_my_enabled = TLObject.hasFlag(this.flags2, 8388608);
        this.noforwards_peer_enabled = TLObject.hasFlag(this.flags2, 16777216);
        this.unofficial_security_risk = TLObject.hasFlag(this.flags2, 67108864);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.about = inputSerializedData.readString(z);
        }
        this.settings = kic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2097152)) {
            this.personal_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.profile_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            this.fallback_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.notify_settings = hic.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.bot_info = oqb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
        this.common_chats_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.theme = uwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.private_forward_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.bot_group_admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.bot_broadcast_admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            this.wallpaper = s1d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.stories = nic.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.business_work_hours = csb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 2)) {
            this.business_location = zrb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 4)) {
            this.business_greeting_message = xrb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 8)) {
            this.business_away_message = qrb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.business_intro = yrb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.birthday = gqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 64)) {
            this.personal_channel_id = inputSerializedData.readInt64(z);
            this.personal_channel_message = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.stargifts_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.starref_program = kqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 4096)) {
            this.bot_verification = orb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 16384)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 32768)) {
            this.disallowed_stargifts = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 131072)) {
            this.stars_rating = oqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.stars_my_pending_rating = oqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars_my_pending_rating_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 1048576)) {
            this.main_tab = xkc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 2097152)) {
            this.saved_music = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 4194304)) {
            this.note = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 33554432)) {
            this.bot_manager_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 524288)) {
            this.wallet_card = TL_wallet.card.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 134217728)) {
            this.share_theme = poc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 268435456)) {
            int readInt323 = inputSerializedData.readInt32(z);
            if (2082111522 != readInt323) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.bot_profile_widget = (nrb) TLObject.TLdeserialize("botProfileWidget", tLObject, inputSerializedData, readInt323, z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        outputSerializedData.writeInt32(315061421);
        int flag = TLObject.setFlag(this.flags, 1, this.blocked);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.phone_calls_available);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.phone_calls_private);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.can_pin_message);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4096, this.has_scheduled);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 8192, this.video_calls_available);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 1048576, this.voice_messages_forbidden);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 8388608, this.translations_disabled);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 67108864, this.stories_pinned_available);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 134217728, this.blocked_my_stories_from);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 268435456, this.wallpaper_overridden);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 536870912, this.contact_require_premium);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 1073741824, this.read_dates_private);
        this.flags = flag13;
        if (this.theme != null) {
            z = true;
        } else {
            z = false;
        }
        int flag14 = TLObject.setFlag(flag13, 32768, z);
        this.flags = flag14;
        outputSerializedData.writeInt32(flag14);
        int flag15 = TLObject.setFlag(this.flags2, 128, this.sponsored_enabled);
        this.flags2 = flag15;
        int flag16 = TLObject.setFlag(flag15, 512, this.can_view_revenue);
        this.flags2 = flag16;
        int flag17 = TLObject.setFlag(flag16, 1024, this.bot_can_manage_emoji_status);
        this.flags2 = flag17;
        int flag18 = TLObject.setFlag(flag17, 65536, this.display_gifts_button);
        this.flags2 = flag18;
        int flag19 = TLObject.setFlag(flag18, 8388608, this.noforwards_my_enabled);
        this.flags2 = flag19;
        int flag20 = TLObject.setFlag(flag19, 16777216, this.noforwards_peer_enabled);
        this.flags2 = flag20;
        int flag21 = TLObject.setFlag(flag20, 67108864, this.unofficial_security_risk);
        this.flags2 = flag21;
        if (this.stars_rating != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag22 = TLObject.setFlag(flag21, 131072, z2);
        this.flags2 = flag22;
        if (this.stars_my_pending_rating != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag23 = TLObject.setFlag(flag22, 262144, z3);
        this.flags2 = flag23;
        if (this.main_tab != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag24 = TLObject.setFlag(flag23, 1048576, z4);
        this.flags2 = flag24;
        if (this.wallet_card != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        int flag25 = TLObject.setFlag(flag24, 524288, z5);
        this.flags2 = flag25;
        if (this.share_theme != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        int flag26 = TLObject.setFlag(flag25, 134217728, z6);
        this.flags2 = flag26;
        if (this.bot_profile_widget != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        int flag27 = TLObject.setFlag(flag26, 268435456, z7);
        this.flags2 = flag27;
        outputSerializedData.writeInt32(flag27);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.about);
        }
        this.settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2097152)) {
            this.personal_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.profile_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            this.fallback_photo.serializeToStream(outputSerializedData);
        }
        this.notify_settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.bot_info.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.pinned_msg_id);
        }
        outputSerializedData.writeInt32(this.common_chats_count);
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.theme.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.private_forward_name);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.bot_group_admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.bot_broadcast_admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            this.wallpaper.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.stories.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.business_work_hours.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 2)) {
            this.business_location.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 4)) {
            this.business_greeting_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 8)) {
            this.business_away_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.business_intro.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.birthday.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 64)) {
            outputSerializedData.writeInt64(this.personal_channel_id);
            outputSerializedData.writeInt32(this.personal_channel_message);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            outputSerializedData.writeInt32(this.stargifts_count);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.starref_program.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 4096)) {
            this.bot_verification.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 16384)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars);
        }
        if (TLObject.hasFlag(this.flags2, 32768)) {
            this.disallowed_stargifts.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 131072)) {
            this.stars_rating.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.stars_my_pending_rating.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.stars_my_pending_rating_date);
        }
        if (TLObject.hasFlag(this.flags2, 1048576)) {
            this.main_tab.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 2097152)) {
            this.saved_music.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 4194304)) {
            this.note.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 33554432)) {
            outputSerializedData.writeInt64(this.bot_manager_id);
        }
        if (TLObject.hasFlag(this.flags2, 524288)) {
            this.wallet_card.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 134217728)) {
            this.share_theme.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 268435456)) {
            this.bot_profile_widget.serializeToStream(outputSerializedData);
        }
    }
}
