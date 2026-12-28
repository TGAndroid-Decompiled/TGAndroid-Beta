package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public abstract class tzb extends TLObject {
    public int anchor_msg_id;
    public long chat_instance;
    public int date;
    public ArrayList<TLRPC.MessageEntity> entities;
    public int flags;
    public cic from_id;
    public int id;
    public boolean invert_media;
    public TLRPC.MessageMedia media;
    public String message;
    public boolean noforwards;
    public boolean out;
    public cic peer_id;
    public long receiver_id;
    public TLRPC.ReplyMarkup reply_markup;
    public TLRPC.MessageReplyHeader reply_to;
    public ylc rich_message;
    public int top_msg_id;
    public boolean transcribed;
    public ArrayList<ysc> transcription_timestamps;
    public long via_bot_id;
    public boolean welcome;

    public static tzb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_ephemeralMessage_layer229_old;
        switch (i) {
            case -1896618863:
                tL_ephemeralMessage_layer229_old = new TL_ephemeral.TL_ephemeralMessage_layer229_old();
                break;
            case -641278950:
                tL_ephemeralMessage_layer229_old = new TLObject();
                break;
            case -584597783:
                tL_ephemeralMessage_layer229_old = new TLObject();
                break;
            case -73705384:
                tL_ephemeralMessage_layer229_old = new TLObject();
                break;
            default:
                tL_ephemeralMessage_layer229_old = null;
                break;
        }
        return (tzb) TLObject.TLdeserialize("EphemeralMessage", tL_ephemeralMessage_layer229_old, inputSerializedData, i, z);
    }
}
