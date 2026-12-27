package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class nwc extends TLMethod {
    public String api_hash;
    public int api_id;
    public ArrayList<Long> except_ids;
    private int flags;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-547700724 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (iic) TLObject.TLdeserialize("auth.firebasePnvIntent", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "auth.initFirebasePnvLogin";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1682904512);
        int i = this.flags;
        if (this.except_ids != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeLong(outputSerializedData, this.except_ids);
        }
        outputSerializedData.writeInt32(this.api_id);
        outputSerializedData.writeString(this.api_hash);
    }
}
