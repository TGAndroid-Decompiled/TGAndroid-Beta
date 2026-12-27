package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
public enum fgc implements TLEnum {
    videoMessageShapeCircle(-350921608),
    videoMessageShapeHeart(-613324265),
    videoMessageShapeHexagon(1065266307),
    videoMessageShapeSquircle(-405400550);
    
    private final int constructor;

    fgc(int i) {
        this.constructor = i;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
