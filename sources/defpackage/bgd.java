package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class bgd extends TLObject {
    public ArrayList<s8d> users = new ArrayList<>();

    public static bgd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject bgdVar;
        if (i != -1040948989) {
            if (i != 1822232318) {
                bgdVar = null;
            } else {
                bgdVar = new cgd();
            }
        } else {
            bgdVar = new bgd();
        }
        return (bgd) TLObject.TLdeserialize("aicompose.Tones", bgdVar, inputSerializedData, i, z);
    }
}
