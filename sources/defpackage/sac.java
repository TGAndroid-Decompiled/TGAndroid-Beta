package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;
public final class sac extends rac {
    public final byte a;

    public sac(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.users = VectorLegacy.deserialize_IntAsLong(inputSerializedData, z);
                return;
            default:
                int readInt32 = inputSerializedData.readInt32(z);
                ArrayList<Long> arrayList = new ArrayList<>(1);
                arrayList.add(Long.valueOf(readInt32));
                this.users = arrayList;
                return;
        }
    }
}
