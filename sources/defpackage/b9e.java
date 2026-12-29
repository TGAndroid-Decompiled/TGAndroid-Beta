package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class b9e extends TLMethod {
    public int hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1551326360) {
            if (i != 785918357) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.gifts = new ArrayList<>();
                tLObject2.chats = new ArrayList<>();
                tLObject2.users = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (uid) TLObject.TLdeserialize("payments.StarGifts", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getStarGifts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1000983152);
        outputSerializedData.writeInt32(this.hash);
    }
}
