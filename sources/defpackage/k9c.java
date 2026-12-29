package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public abstract class k9c extends TLObject {
    public int flags;
    public g8c monoforum_peer_id;
    public g8c peer;
    public ArrayList<TLRPC.MessageEntity> quote_entities = new ArrayList<>();
    public int quote_offset;
    public ArrayList<TL_iv.RichText> quote_rich;
    public String quote_text;
    public int reply_to_msg_id;
    public g8c reply_to_peer_id;
    public int story_id;

    public static k9c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject k9cVar;
        switch (i) {
            case -2036351472:
                k9cVar = new k9c();
                break;
            case -1334822736:
                k9cVar = new k9c();
                break;
            case 121554949:
                k9cVar = new k9c();
                break;
            case 363917955:
                k9cVar = new TLRPC.TL_inputReplyToStory_layer173();
                break;
            case 583071445:
                k9cVar = new k9c();
                break;
            case 1003796418:
                k9cVar = new k9c();
                break;
            case 1092204894:
                k9cVar = new k9c();
                break;
            case 1484862010:
                k9cVar = new k9c();
                break;
            case 1775660101:
                k9cVar = new k9c();
                break;
            case 1975627120:
                k9cVar = new k9c();
                break;
            default:
                k9cVar = null;
                break;
        }
        return (k9c) TLObject.TLdeserialize("InputReplyTo", k9cVar, inputSerializedData, i, z);
    }
}
