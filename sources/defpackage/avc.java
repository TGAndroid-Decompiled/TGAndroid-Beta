package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class avc extends TLObject {
    public int accent_color;
    public nsb base_theme;
    public int flags;
    public ArrayList<Integer> message_colors = new ArrayList<>();
    public boolean message_colors_animated;
    public int outbox_accent_color;
    public m4d wallpaper;

    public static avc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject avcVar;
        if (i != -1917524116) {
            if (i != -1676371894) {
                if (i != -94849324) {
                    avcVar = null;
                } else {
                    avcVar = new avc();
                }
            } else {
                avcVar = new TLRPC.TL_themeSettings_layer131();
            }
        } else {
            avcVar = new avc();
        }
        return (avc) TLObject.TLdeserialize("ThemeSettings", avcVar, inputSerializedData, i, z);
    }
}
