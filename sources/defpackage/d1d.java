package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class d1d extends TLObject {
    public int accent_color;
    public dlb base_theme;
    public int flags;
    public ArrayList<Integer> message_colors = new ArrayList<>();
    public boolean message_colors_animated;
    public int outbox_accent_color;
    public ibd wallpaper;

    public static d1d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject d1dVar;
        if (i != -1917524116) {
            if (i != -1676371894) {
                if (i != -94849324) {
                    d1dVar = null;
                } else {
                    d1dVar = new d1d();
                }
            } else {
                d1dVar = new TLRPC.TL_themeSettings_layer131();
            }
        } else {
            d1dVar = new d1d();
        }
        return (d1d) TLObject.TLdeserialize("ThemeSettings", d1dVar, inputSerializedData, i, z);
    }
}
