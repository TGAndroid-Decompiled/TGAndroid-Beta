package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class c1d extends TLObject {
    public long access_hash;
    public boolean creator;
    public TLRPC.Document document;
    public String emoticon;
    public boolean for_chat;
    public long id;
    public int installs_count;
    public boolean isDefault;
    public ArrayList<d1d> settings = new ArrayList<>();
    public String slug;
    public String title;

    public static c1d a(InputSerializedData inputSerializedData, int i, boolean z) {
        c1d c1dVar;
        switch (i) {
            case -1609668650:
                c1dVar = new c1d();
                break;
            case -402474788:
                c1dVar = new c1d();
                break;
            case -136770336:
                c1dVar = new c1d();
                break;
            case 42930452:
                c1dVar = new c1d();
                break;
            case 1211967244:
                c1dVar = new c1d();
                break;
            default:
                c1dVar = null;
                break;
        }
        return (c1d) TLObject.TLdeserialize("Theme", c1dVar, inputSerializedData, i, z);
    }
}
