package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class l5c extends TLObject {
    public int flags;
    public h4c monoforum_peer_id;
    public h4c peer;
    public ArrayList<fec> quote_entities = new ArrayList<>();
    public int quote_offset;
    public ArrayList<urc> quote_rich;
    public String quote_text;
    public int reply_to_msg_id;
    public h4c reply_to_peer_id;
    public int story_id;

    public static l5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        l5c l5cVar;
        switch (i) {
            case -2036351472:
                l5cVar = new l5c();
                break;
            case -1334822736:
                l5cVar = new l5c();
                break;
            case 121554949:
                l5cVar = new l5c();
                break;
            case 363917955:
                l5cVar = new l5c();
                break;
            case 583071445:
                l5cVar = new l5c();
                break;
            case 1003796418:
                l5cVar = new l5c();
                break;
            case 1092204894:
                l5cVar = new l5c();
                break;
            case 1484862010:
                l5cVar = new l5c();
                break;
            case 1775660101:
                l5cVar = new l5c();
                break;
            case 1975627120:
                l5cVar = new l5c();
                break;
            default:
                l5cVar = null;
                break;
        }
        return (l5c) TLObject.TLdeserialize("InputReplyTo", l5cVar, inputSerializedData, i, z);
    }
}
