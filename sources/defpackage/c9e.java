package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class c9e extends TLMethod {
    public b9c bot;
    public boolean fallback;
    private int flags;
    public e6c id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return vgd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "photos.updateProfilePhoto";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(166207545);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.fallback);
        this.flags = flag;
        if (this.bot == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.bot.serializeToStream(outputSerializedData);
        }
        this.id.serializeToStream(outputSerializedData);
    }
}
