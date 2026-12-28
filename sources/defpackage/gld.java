package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class gld extends TLMethod {
    public i9c wallpaper;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return s1d.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.getWallPaper";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-57811990);
        this.wallpaper.serializeToStream(outputSerializedData);
    }
}
