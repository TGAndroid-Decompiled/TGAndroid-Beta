package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;
public enum p1c implements TLEnum {
    baseThemeArctic(1527845466),
    baseThemeClassic(-1012849566),
    baseThemeDay(-69724536),
    baseThemeNight(-1212997976),
    baseThemeTinted(1834973166);
    
    private final int constructor;

    p1c(int i) {
        this.constructor = i;
    }

    public static p1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        p1c p1cVar;
        switch (i) {
            case -1212997976:
                p1cVar = baseThemeNight;
                break;
            case -1012849566:
                p1cVar = baseThemeClassic;
                break;
            case -69724536:
                p1cVar = baseThemeDay;
                break;
            case 1527845466:
                p1cVar = baseThemeArctic;
                break;
            case 1834973166:
                p1cVar = baseThemeTinted;
                break;
            default:
                p1cVar = null;
                break;
        }
        if (p1cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "BaseTheme", i, z);
        }
        return p1cVar;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
