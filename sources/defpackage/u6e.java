package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class u6e extends TLMethod {
    public boolean archive;
    private int flags;
    public ArrayList<oac> stickersets;
    public boolean unarchive;
    public boolean uninstall;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new akd((byte) 13));
    }

    @Override
    public final String getName() {
        return "messages.toggleStickerSets";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1257951254);
        int flag = TLObject.setFlag(this.flags, 1, this.uninstall);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.archive);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.unarchive);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        Vector.serialize(outputSerializedData, this.stickersets);
    }
}
