package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum ekd implements TLEnum {
    fileGif(-891180321),
    fileJpeg(8322574),
    fileMov(1258941372),
    fileMp3(1384777335),
    fileMp4(-1278304028),
    filePartial(1086091090),
    filePdf(-1373745011),
    filePng(172975040),
    fileUnknown(-1432995067),
    fileWebp(276907596);
    
    private final int constructor;

    ekd(int i) {
        this.constructor = i;
    }

    public static ekd a(InputSerializedData inputSerializedData, int i, boolean z) {
        ekd ekdVar;
        switch (i) {
            case -1432995067:
                ekdVar = fileUnknown;
                break;
            case -1373745011:
                ekdVar = filePdf;
                break;
            case -1278304028:
                ekdVar = fileMp4;
                break;
            case -891180321:
                ekdVar = fileGif;
                break;
            case 8322574:
                ekdVar = fileJpeg;
                break;
            case 172975040:
                ekdVar = filePng;
                break;
            case 276907596:
                ekdVar = fileWebp;
                break;
            case 1086091090:
                ekdVar = filePartial;
                break;
            case 1258941372:
                ekdVar = fileMov;
                break;
            case 1384777335:
                ekdVar = fileMp3;
                break;
            default:
                ekdVar = null;
                break;
        }
        if (ekdVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "storage.FileType", i, z);
        }
        return ekdVar;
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
