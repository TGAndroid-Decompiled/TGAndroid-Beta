package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class auc extends TLMethod {
    public TLRPC.TL_wallPaperSettings settings;
    public boolean unsave;
    public TLRPC.InputWallPaper wallpaper;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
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
