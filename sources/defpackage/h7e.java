package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class h7e extends TLMethod {
    private int flags;
    public aic info;
    public l4c invoice;
    public boolean save;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-784000893 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.shipping_options = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (mgd) TLObject.TLdeserialize("payments.validatedRequestedInfo", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.validateRequestedInfo";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1228345045);
        int flag = TLObject.setFlag(this.flags, 1, this.save);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.invoice.serializeToStream(outputSerializedData);
        this.info.serializeToStream(outputSerializedData);
    }
}
