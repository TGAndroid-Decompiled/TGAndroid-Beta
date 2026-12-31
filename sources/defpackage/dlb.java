package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum dlb implements TLEnum {
    baseThemeArctic(1527845466),
    baseThemeClassic(-1012849566),
    baseThemeDay(-69724536),
    baseThemeNight(-1212997976),
    baseThemeTinted(1834973166);
    
    private final int constructor;

    dlb(int i) {
        this.constructor = i;
    }

    public static dlb a(InputSerializedData inputSerializedData, int i, boolean z) {
        dlb dlbVar;
        switch (i) {
            case -1212997976:
                dlbVar = baseThemeNight;
                break;
            case -1012849566:
                dlbVar = baseThemeClassic;
                break;
            case -69724536:
                dlbVar = baseThemeDay;
                break;
            case 1527845466:
                dlbVar = baseThemeArctic;
                break;
            case 1834973166:
                dlbVar = baseThemeTinted;
                break;
            default:
                dlbVar = null;
                break;
        }
        if (dlbVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "BaseTheme", i, z);
        }
        return dlbVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
