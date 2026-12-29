package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class fee extends TLMethod {
    public boolean cdn_supported;
    private int flags;
    public int limit;
    public h6c location;
    public long offset;
    public boolean precise;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -242427324) {
            if (i != 157948117) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.file_hashes = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (ild) TLObject.TLdeserialize("upload.File", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "upload.getFile";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1101843010);
        int flag = TLObject.setFlag(this.flags, 1, this.precise);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.cdn_supported);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.location.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
