package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class s0d extends TLObject {
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public int date;
    public fac message;
    public long paid_reaction_count;
    public boolean paid_unlocked;
    public bnc peer_id;
    public qqc reaction;
    public e0d story;
    public long user_id;

    public static s0d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1870436597:
                tLObject = new TLObject();
                break;
            case -1329730875:
                tLObject = new TLObject();
                break;
            case -1116418231:
                tLObject = new TLObject();
                break;
            case 253083585:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (s0d) TLObject.TLdeserialize("StoryView", tLObject, inputSerializedData, i, z);
    }
}
