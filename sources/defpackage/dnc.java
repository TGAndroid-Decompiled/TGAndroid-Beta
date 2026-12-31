package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class dnc extends TLObject {
    public int accent_color;
    public long background_emoji_id;
    public long collectible_id;
    public int color;
    public ArrayList<Integer> colors = null;
    public int dark_accent_color;
    public ArrayList<Integer> dark_colors;
    public int flags;
    public long gift_emoji_id;

    public static dnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        dnc dncVar;
        if (i != -1253352753) {
            if (i != -1192589655) {
                if (i != -1178573926) {
                    dncVar = null;
                } else {
                    dncVar = new dnc();
                }
            } else {
                dncVar = new dnc();
            }
        } else {
            dncVar = new dnc();
        }
        return (dnc) TLObject.TLdeserialize("PeerColor", dncVar, inputSerializedData, i, z);
    }
}
