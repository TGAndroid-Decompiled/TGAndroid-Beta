package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
public final class j4d extends f4d {
    public d4d shape;

    @Override
    public final String getName() {
        return "videoMessageTrackEventDataShape";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        d4d d4dVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -613324265:
                d4dVar = d4d.videoMessageShapeHeart;
                break;
            case -405400550:
                d4dVar = d4d.videoMessageShapeSquircle;
                break;
            case -350921608:
                d4dVar = d4d.videoMessageShapeCircle;
                break;
            case 1065266307:
                d4dVar = d4d.videoMessageShapeHexagon;
                break;
            default:
                d4dVar = null;
                break;
        }
        if (d4dVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "VideoMessageShape", readInt32, z);
        }
        this.shape = d4dVar;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(395493234);
        this.shape.serializeToStream(outputSerializedData);
    }
}
