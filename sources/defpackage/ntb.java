package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ntb extends TLObject {
    public z4d content;
    public String description;
    public TLRPC.Document document;
    public String id;
    public TLRPC.Photo photo;
    public long query_id;
    public btb send_message;
    public z4d thumb;
    public String title;
    public boolean transcribed;
    public ArrayList<qvc> transcription_timestamps;
    public String type;
    public String url;

    public static ntb a(InputSerializedData inputSerializedData, int i, boolean z) {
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
        return (ntb) TLObject.TLdeserialize("BotInlineResult", tLObject, inputSerializedData, i, z);
    }
}
