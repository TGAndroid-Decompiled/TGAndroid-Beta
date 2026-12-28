package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public abstract class t6c extends TLObject {
    public int flags;
    public p5c monoforum_peer_id;
    public p5c peer;
    public ArrayList<TLRPC.MessageEntity> quote_entities = new ArrayList<>();
    public int quote_offset;
    public ArrayList<TL_iv.RichText> quote_rich;
    public String quote_text;
    public int reply_to_msg_id;
    public p5c reply_to_peer_id;
    public int story_id;

    public static t6c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject t6cVar;
        switch (i) {
            case -2036351472:
                t6cVar = new t6c();
                break;
            case -1334822736:
                t6cVar = new t6c();
                break;
            case 121554949:
                t6cVar = new t6c();
                break;
            case 363917955:
                t6cVar = new TLRPC.TL_inputReplyToStory_layer173();
                break;
            case 583071445:
                t6cVar = new t6c();
                break;
            case 1003796418:
                t6cVar = new t6c();
                break;
            case 1092204894:
                t6cVar = new t6c();
                break;
            case 1484862010:
                t6cVar = new t6c();
                break;
            case 1775660101:
                t6cVar = new t6c();
                break;
            case 1975627120:
                t6cVar = new t6c();
                break;
            default:
                t6cVar = null;
                break;
        }
        return (t6c) TLObject.TLdeserialize("InputReplyTo", t6cVar, inputSerializedData, i, z);
    }
}
