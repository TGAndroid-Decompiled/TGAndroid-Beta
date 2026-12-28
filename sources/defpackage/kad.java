package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class kad extends TLObject {
    public int cache_time;
    public int flags;
    public boolean gallery;
    public String next_offset;
    public long query_id;
    public n1c switch_pm;
    public o1c switch_webview;
    public ArrayList<frb> results = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();

    public static kad TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject kadVar;
        if (i != -1803769784) {
            if (i != -858565059) {
                if (i != -534646026) {
                    kadVar = null;
                } else {
                    kadVar = new kad();
                }
            } else {
                kadVar = new TLRPC.TL_messages_botResults_layer71();
            }
        } else {
            kadVar = new kad();
        }
        return (kad) TLObject.TLdeserialize("messages.BotResults", kadVar, inputSerializedData, i, z);
    }
}
