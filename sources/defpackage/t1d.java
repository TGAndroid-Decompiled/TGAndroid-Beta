package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class t1d extends TLObject {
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

    public static t1d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject v1dVar;
        switch (i) {
            case -1590738760:
                v1dVar = new v1d((byte) 0);
                break;
            case 84438264:
                v1dVar = new v1d((byte) 1);
                break;
            case 499236004:
                v1dVar = new v1d((byte) 2);
                break;
            case 925826256:
                v1dVar = new TLObject();
                break;
            default:
                v1dVar = null;
                break;
        }
        return (t1d) TLObject.TLdeserialize("WallPaperSettings", v1dVar, inputSerializedData, i, z);
    }
}
