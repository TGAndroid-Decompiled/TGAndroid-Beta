package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class fxb extends TLObject {
    public int anchor_msg_id;
    public long chat_instance;
    public int date;
    public ArrayList<fec> entities;
    public int flags;
    public bnc from_id;
    public int id;
    public boolean invert_media;
    public mfc media;
    public String message;
    public boolean noforwards;
    public boolean out;
    public bnc peer_id;
    public long receiver_id;
    public TLRPC.ReplyMarkup reply_markup;
    public ihc reply_to;
    public trc rich_message;
    public int top_msg_id;
    public boolean transcribed;
    public ArrayList<z1d> transcription_timestamps;
    public long via_bot_id;
    public boolean welcome;

    public static fxb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -641278950) {
            if (i != -584597783) {
                if (i != -73705384) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (fxb) TLObject.TLdeserialize("EphemeralMessage", tLObject, inputSerializedData, i, z);
    }
}
