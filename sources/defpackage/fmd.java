package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class fmd extends TLMethod {
    public t1d settings;
    public boolean unsave;
    public i9c wallpaper;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new dhd((byte) 14));
    }

    @Override
    public final String getName() {
        return "account.saveWallPaper";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1817860919);
        this.wallpaper.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.unsave);
        this.settings.serializeToStream(outputSerializedData);
    }
}
