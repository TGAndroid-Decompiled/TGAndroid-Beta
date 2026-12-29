package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class edd extends TLObject {
    public int cache_time;
    public int flags;
    public boolean gallery;
    public String next_offset;
    public long query_id;
    public e4c switch_pm;
    public f4c switch_webview;
    public ArrayList<ntb> results = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    public static edd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject eddVar;
        if (i != -1803769784) {
            if (i != -858565059) {
                if (i != -534646026) {
                    eddVar = null;
                } else {
                    eddVar = new edd();
                }
            } else {
                eddVar = new TLRPC.TL_messages_botResults_layer71();
            }
        } else {
            eddVar = new edd();
        }
        return (edd) TLObject.TLdeserialize("messages.BotResults", eddVar, inputSerializedData, i, z);
    }
}
