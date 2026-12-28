package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum khd implements TLEnum {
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

    khd(int i) {
        this.constructor = i;
    }

    public static khd a(InputSerializedData inputSerializedData, int i, boolean z) {
        khd khdVar;
        switch (i) {
            case -1432995067:
                khdVar = fileUnknown;
                break;
            case -1373745011:
                khdVar = filePdf;
                break;
            case -1278304028:
                khdVar = fileMp4;
                break;
            case -891180321:
                khdVar = fileGif;
                break;
            case 8322574:
                khdVar = fileJpeg;
                break;
            case 172975040:
                khdVar = filePng;
                break;
            case 276907596:
                khdVar = fileWebp;
                break;
            case 1086091090:
                khdVar = filePartial;
                break;
            case 1258941372:
                khdVar = fileMov;
                break;
            case 1384777335:
                khdVar = fileMp3;
                break;
            default:
                khdVar = null;
                break;
        }
        if (khdVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "storage.FileType", i, z);
        }
        return khdVar;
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
