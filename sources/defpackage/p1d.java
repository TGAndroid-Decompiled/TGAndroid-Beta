package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
public final class p1d extends l1d {
    public j1d shape;

    @Override
    public final String getName() {
        return "videoMessageTrackEventDataShape";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        j1d j1dVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -613324265:
                j1dVar = j1d.videoMessageShapeHeart;
                break;
            case -405400550:
                j1dVar = j1d.videoMessageShapeSquircle;
                break;
            case -350921608:
                j1dVar = j1d.videoMessageShapeCircle;
                break;
            case 1065266307:
                j1dVar = j1d.videoMessageShapeHexagon;
                break;
            default:
                j1dVar = null;
                break;
        }
        if (j1dVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "VideoMessageShape", readInt32, z);
        }
        this.shape = j1dVar;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(395493234);
        this.shape.serializeToStream(outputSerializedData);
    }
}
