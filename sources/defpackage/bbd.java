package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
public final class bbd extends xad {
    public vad shape;

    @Override
    public final String getName() {
        return "videoMessageTrackEventDataShape";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        vad vadVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -613324265:
                vadVar = vad.videoMessageShapeHeart;
                break;
            case -405400550:
                vadVar = vad.videoMessageShapeSquircle;
                break;
            case -350921608:
                vadVar = vad.videoMessageShapeCircle;
                break;
            case 1065266307:
                vadVar = vad.videoMessageShapeHexagon;
                break;
            default:
                vadVar = null;
                break;
        }
        if (vadVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "VideoMessageShape", readInt32, z);
        }
        this.shape = vadVar;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(395493234);
        this.shape.serializeToStream(outputSerializedData);
    }
}
