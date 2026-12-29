package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class qgd extends TLObject {
    public int first_after_posts;
    public int flags;
    public int posts_between;
    public ArrayList<trc> messages = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    public static qgd a(InputSerializedData inputSerializedData, int i, boolean z) {
        qgd qgdVar;
        if (i != -1700475233) {
            if (i != -2464403) {
                if (i != 406407439) {
                    qgdVar = null;
                } else {
                    qgdVar = new qgd();
                }
            } else {
                qgdVar = new qgd();
            }
        } else {
            qgdVar = new qgd();
        }
        return (qgd) TLObject.TLdeserialize("messages.SponsoredMessages", qgdVar, inputSerializedData, i, z);
    }
}
