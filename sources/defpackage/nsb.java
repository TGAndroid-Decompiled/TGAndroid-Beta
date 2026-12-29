package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum nsb implements TLEnum {
    baseThemeArctic(1527845466),
    baseThemeClassic(-1012849566),
    baseThemeDay(-69724536),
    baseThemeNight(-1212997976),
    baseThemeTinted(1834973166);
    
    private final int constructor;

    nsb(int i) {
        this.constructor = i;
    }

    public static nsb a(InputSerializedData inputSerializedData, int i, boolean z) {
        nsb nsbVar;
        switch (i) {
            case -1212997976:
                nsbVar = baseThemeNight;
                break;
            case -1012849566:
                nsbVar = baseThemeClassic;
                break;
            case -69724536:
                nsbVar = baseThemeDay;
                break;
            case 1527845466:
                nsbVar = baseThemeArctic;
                break;
            case 1834973166:
                nsbVar = baseThemeTinted;
                break;
            default:
                nsbVar = null;
                break;
        }
        if (nsbVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "BaseTheme", i, z);
        }
        return nsbVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return mob.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
