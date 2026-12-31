package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum vad implements TLEnum {
    videoMessageShapeCircle(-350921608),
    videoMessageShapeHeart(-613324265),
    videoMessageShapeHexagon(1065266307),
    videoMessageShapeSquircle(-405400550);
    
    private final int constructor;

    vad(int i) {
        this.constructor = i;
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
