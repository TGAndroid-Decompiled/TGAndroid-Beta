package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class end extends TLMethod {
    public u4c link;
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return eub.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.editBusinessChatLink";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1942744913);
        outputSerializedData.writeString(this.slug);
        this.link.serializeToStream(outputSerializedData);
    }
}
