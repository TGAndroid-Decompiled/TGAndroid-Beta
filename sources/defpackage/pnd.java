package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class pnd extends TLObject {
    public ArrayList<TLRPC.Document> animatedEmoji;
    public int count;
    public int flags;
    public int next_rate;
    public int offset_id_offset;
    public int pts;
    public mtc search_flood;
    public ArrayList<fac> messages = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static pnd a(InputSerializedData inputSerializedData, int i, boolean z) {
        tnd tndVar;
        switch (i) {
            case -1938715001:
                rnd rndVar = new rnd();
                rndVar.topics = new ArrayList<>();
                tndVar = rndVar;
                break;
            case -948520370:
                ?? pndVar = new pnd();
                pndVar.topics = new ArrayList<>();
                tndVar = pndVar;
                break;
            case 494135274:
                tndVar = new rnd();
                break;
            case 978610270:
                tnd tndVar2 = new tnd();
                tndVar2.topics = new ArrayList<>();
                tndVar = tndVar2;
                break;
            case 1595959062:
                tndVar = new tnd();
                break;
            case 1951620897:
                tndVar = new pnd();
                break;
            case 1982539325:
                tnd tndVar3 = new tnd();
                tndVar3.topics = new ArrayList<>();
                tndVar = tndVar3;
                break;
            default:
                tndVar = null;
                break;
        }
        return (pnd) TLObject.TLdeserialize("messages.Messages", tndVar, inputSerializedData, i, z);
    }
}
