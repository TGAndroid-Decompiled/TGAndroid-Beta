package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class dsc extends TLObject {
    public int forwards_count;
    public boolean has_viewers;
    public int reactions_count;
    public int views_count;
    public ArrayList<TLRPC.ReactionCount> reactions = new ArrayList<>();
    public ArrayList<Long> recent_viewers = new ArrayList<>();

    public static dsc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject dscVar;
        if (i != -1923523370) {
            if (i != -968094825) {
                if (i != -748199729) {
                    dscVar = null;
                } else {
                    dscVar = new fsc((byte) 0);
                }
            } else {
                dscVar = new fsc((byte) 1);
            }
        } else {
            dscVar = new dsc();
        }
        return (dsc) TLObject.TLdeserialize("StoryViews", dscVar, inputSerializedData, i, z);
    }
}
