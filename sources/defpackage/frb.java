package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class frb extends TLObject {
    public f2d content;
    public String description;
    public TLRPC.Document document;
    public String id;
    public TLRPC.Photo photo;
    public long query_id;
    public tqb send_message;
    public f2d thumb;
    public String title;
    public boolean transcribed;
    public ArrayList<ysc> transcription_timestamps;
    public String type;
    public String url;

    public static frb a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (frb) TLObject.TLdeserialize("BotInlineResult", tLObject, inputSerializedData, i, z);
    }
}
