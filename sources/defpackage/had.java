package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class had extends TLMethod {
    public TLRPC.InputUser bot;
    public boolean compact;
    private int flags;
    public boolean fullscreen;
    public TLRPC.InputPeer peer;
    public String platform;
    public String start_param;
    public l2c theme_params;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_webViewResultUrl.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.requestMainWebView";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-908059013);
        int flag = TLObject.setFlag(this.flags, 128, this.compact);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 256, this.fullscreen);
        this.flags = flag2;
        boolean z2 = false;
        if (this.start_param != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z);
        this.flags = flag3;
        if (this.theme_params != null) {
            z2 = true;
        }
        int flag4 = TLObject.setFlag(flag3, 1, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        this.bot.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.start_param);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.platform);
    }
}
