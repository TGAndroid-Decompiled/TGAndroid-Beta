package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class exd extends TLMethod {
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -842824308) {
            if (i != 471437699) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.wallpapers = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (mfd) TLObject.TLdeserialize("account.WallPapers", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.getWallPapers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(127302966);
        outputSerializedData.writeInt64(this.hash);
    }
}
