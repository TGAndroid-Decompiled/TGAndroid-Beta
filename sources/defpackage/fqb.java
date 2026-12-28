package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum fqb implements TLEnum {
    baseThemeArctic(1527845466),
    baseThemeClassic(-1012849566),
    baseThemeDay(-69724536),
    baseThemeNight(-1212997976),
    baseThemeTinted(1834973166);
    
    private final int constructor;

    fqb(int i) {
        this.constructor = i;
    }

    public static fqb a(InputSerializedData inputSerializedData, int i, boolean z) {
        fqb fqbVar;
        switch (i) {
            case -1212997976:
                fqbVar = baseThemeNight;
                break;
            case -1012849566:
                fqbVar = baseThemeClassic;
                break;
            case -69724536:
                fqbVar = baseThemeDay;
                break;
            case 1527845466:
                fqbVar = baseThemeArctic;
                break;
            case 1834973166:
                fqbVar = baseThemeTinted;
                break;
            default:
                fqbVar = null;
                break;
        }
        if (fqbVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "BaseTheme", i, z);
        }
        return fqbVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
