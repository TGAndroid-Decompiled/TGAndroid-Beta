package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class hsc extends TLObject {
    public int accent_color;
    public fqb base_theme;
    public int flags;
    public ArrayList<Integer> message_colors = new ArrayList<>();
    public boolean message_colors_animated;
    public int outbox_accent_color;
    public s1d wallpaper;

    public static hsc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject hscVar;
        if (i != -1917524116) {
            if (i != -1676371894) {
                if (i != -94849324) {
                    hscVar = null;
                } else {
                    hscVar = new hsc();
                }
            } else {
                hscVar = new TLRPC.TL_themeSettings_layer131();
            }
        } else {
            hscVar = new hsc();
        }
        return (hsc) TLObject.TLdeserialize("ThemeSettings", hscVar, inputSerializedData, i, z);
    }
}
