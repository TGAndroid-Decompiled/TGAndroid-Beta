package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class tyb extends TLObject {
    public long access_hash;
    public boolean can_change_join_muted;
    public boolean can_change_messages_enabled;
    public boolean can_start_video;
    public boolean creator;
    public bnc default_send_as;
    public int flags;
    public long id;
    public String invite_link;
    public boolean join_date_asc;
    public boolean join_muted;
    public boolean messages_enabled;
    public int participants_count;
    public int record_start_date;
    public boolean record_video_active;
    public boolean rtmp_stream;
    public int schedule_date;
    public boolean schedule_start_subscribed;
    public long send_paid_messages_stars;
    public int stream_dc_id;
    public String title;
    public int unmuted_video_count;
    public int unmuted_video_limit;
    public int version;

    public static tyb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_groupCall_layer201;
        switch (i) {
            case -839330845:
                tL_groupCall_layer201 = new TLRPC.TL_groupCall_layer201();
                break;
            case -711498484:
                tL_groupCall_layer201 = new TLRPC.TL_groupCall_layer201_2();
                break;
            case -273500649:
                tL_groupCall_layer201 = new TLObject();
                break;
            case 1429932961:
                tL_groupCall_layer201 = new TLObject();
                break;
            case 2004925620:
                tL_groupCall_layer201 = new TLObject();
                break;
            default:
                tL_groupCall_layer201 = null;
                break;
        }
        return (tyb) TLObject.TLdeserialize("GroupCall", tL_groupCall_layer201, inputSerializedData, i, z);
    }
}
