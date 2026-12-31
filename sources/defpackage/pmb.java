package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class pmb extends TLObject {
    public ocd content;
    public String description;
    public TLRPC.Document document;
    public String id;
    public TLRPC.Photo photo;
    public long query_id;
    public amb send_message;
    public ocd thumb;
    public String title;
    public boolean transcribed;
    public ArrayList<z1d> transcription_timestamps;
    public String type;
    public String url;

    public static pmb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1832358669) {
            if (i != 295067450) {
                if (i != 400266251) {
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
        return (pmb) TLObject.TLdeserialize("BotInlineResult", tLObject, inputSerializedData, i, z);
    }
}
