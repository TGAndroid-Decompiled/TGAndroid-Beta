package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
public final class lgc extends hgc {
    public fgc shape;

    @Override
    public final String getName() {
        return "videoMessageTrackEventDataShape";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        fgc fgcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -613324265:
                fgcVar = fgc.videoMessageShapeHeart;
                break;
            case -405400550:
                fgcVar = fgc.videoMessageShapeSquircle;
                break;
            case -350921608:
                fgcVar = fgc.videoMessageShapeCircle;
                break;
            case 1065266307:
                fgcVar = fgc.videoMessageShapeHexagon;
                break;
            default:
                fgcVar = null;
                break;
        }
        if (fgcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "VideoMessageShape", readInt32, z);
        }
        this.shape = fgcVar;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(395493234);
        this.shape.serializeToStream(outputSerializedData);
    }
}
