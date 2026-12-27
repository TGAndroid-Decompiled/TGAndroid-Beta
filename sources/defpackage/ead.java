package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ead extends TLMethod {
    public s3c app;
    public boolean compact;
    private int flags;
    public boolean fullscreen;
    public TLRPC.InputPeer peer;
    public String platform;
    public String start_param;
    public l2c theme_params;
    public boolean write_allowed;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_webViewResultUrl.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.requestAppWebView";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1398901710);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.write_allowed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 128, this.compact);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 256, this.fullscreen);
        this.flags = flag3;
        if (this.start_param != null) {
            z = true;
        } else {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 2, z);
        this.flags = flag4;
        if (this.theme_params == null) {
            z2 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 4, z2);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        this.peer.serializeToStream(outputSerializedData);
        this.app.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.start_param);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.platform);
    }
}
