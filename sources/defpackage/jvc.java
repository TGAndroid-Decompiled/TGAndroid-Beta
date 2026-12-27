package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
public final class jvc extends TLMethod {
    public boolean display_close_button;
    private int flags;
    public boolean open_external_browser;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.updateWebBrowserSettings";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1696627970);
        int flag = TLObject.setFlag(this.flags, 1, this.open_external_browser);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.display_close_button);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }
}
