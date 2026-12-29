package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class clc extends TLObject {
    public boolean add_contact;
    public boolean autoarchived;
    public boolean block_contact;
    public long bot_inviter_id;
    public long bot_owner_id;
    public boolean business_bot_can_reply;
    public long business_bot_id;
    public String business_bot_manage_url;
    public boolean business_bot_paused;
    public long charge_paid_message_stars;
    public int flags;
    public int geo_distance;
    public boolean invite_members;
    public int name_change_date;
    public boolean need_contacts_exception;
    public String phone_country;
    public int photo_change_date;
    public String registration_month;
    public boolean report_geo;
    public boolean report_spam;
    public boolean request_chat_broadcast;
    public int request_chat_date;
    public String request_chat_title;
    public boolean share_contact;
    public boolean spam;

    public static clc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject elcVar;
        switch (i) {
            case -1525149427:
                elcVar = new elc((byte) 0);
                break;
            case -1395233698:
                elcVar = new elc((byte) 1);
                break;
            case -193510921:
                elcVar = new elc((byte) 2);
                break;
            case 608290891:
                elcVar = new TLObject();
                break;
            default:
                elcVar = null;
                break;
        }
        return (clc) TLObject.TLdeserialize("PeerSettings", elcVar, inputSerializedData, i, z);
    }
}
