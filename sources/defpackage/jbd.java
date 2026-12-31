package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class jbd extends TLObject {
    public int background_color;
    public boolean blur;
    public String emoticon;
    public int flags;
    public int fourth_background_color;
    public int intensity;
    public boolean motion;
    public int rotation;
    public int second_background_color;
    public int third_background_color;

    public static jbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject lbdVar;
        switch (i) {
            case -1590738760:
                lbdVar = new lbd((byte) 0);
                break;
            case 84438264:
                lbdVar = new lbd((byte) 1);
                break;
            case 499236004:
                lbdVar = new lbd((byte) 2);
                break;
            case 925826256:
                lbdVar = new TLObject();
                break;
            default:
                lbdVar = null;
                break;
        }
        return (jbd) TLObject.TLdeserialize("WallPaperSettings", lbdVar, inputSerializedData, i, z);
    }
}
