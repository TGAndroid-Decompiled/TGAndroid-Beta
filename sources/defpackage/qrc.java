package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
public final class qrc extends TLMethod {
    public TL_account.TL_inputBusinessChatLink link;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.TL_businessChatLink.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.createBusinessChatLink";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2007898482);
        this.link.serializeToStream(outputSerializedData);
    }
}
