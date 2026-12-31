package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class kld extends TLObject {
    public int cache_time;
    public int flags;
    public boolean gallery;
    public String next_offset;
    public long query_id;
    public hzb switch_pm;
    public izb switch_webview;
    public ArrayList<pmb> results = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static kld a(InputSerializedData inputSerializedData, int i, boolean z) {
        kld kldVar;
        if (i != -1803769784) {
            if (i != -858565059) {
                if (i != -534646026) {
                    kldVar = null;
                } else {
                    kldVar = new kld();
                }
            } else {
                kldVar = new kld();
                kldVar.users = new ArrayList<>();
            }
        } else {
            kldVar = new kld();
        }
        return (kld) TLObject.TLdeserialize("messages.BotResults", kldVar, inputSerializedData, i, z);
    }
}
