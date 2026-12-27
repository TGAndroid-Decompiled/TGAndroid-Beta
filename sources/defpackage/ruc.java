package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ruc extends TLMethod {
    public boolean delete;
    public int flags;
    public boolean open_external_browser;
    public String url;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.toggleWebBrowserSettingsException";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1626161705);
        int flag = TLObject.setFlag(this.flags, 2, this.delete);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.open_external_browser);
        }
        outputSerializedData.writeString(this.url);
    }
}
