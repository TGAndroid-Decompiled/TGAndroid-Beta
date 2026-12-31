package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.Vector;
public final class pkf implements yjf {
    public final byte a;
    public final OutputSerializedData b;

    public pkf(OutputSerializedData outputSerializedData, byte b) {
        this.a = b;
        this.b = outputSerializedData;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        OutputSerializedData outputSerializedData = this.b;
        switch (b) {
            case 0:
                outputSerializedData.writeString((String) obj);
                return;
            case 1:
                outputSerializedData.writeInt64(((Long) obj).longValue());
                return;
            case 2:
                outputSerializedData.writeInt32(((Integer) obj).intValue());
                return;
            case 3:
                Vector.a(outputSerializedData, (TLEnum) obj);
                return;
            default:
                outputSerializedData.writeByteArray((byte[]) obj);
                return;
        }
    }
}
