package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iad extends TLMethod {
    public TLRPC.InputUser bot;
    public boolean compact;
    private int flags;
    public boolean from_side_menu;
    public boolean from_switch_webview;
    public boolean fullscreen;
    public String platform;
    public String start_param;
    public l2c theme_params;
    public String url;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_webViewResultUrl.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.requestSimpleWebView";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(1094336115);
        int flag = TLObject.setFlag(this.flags, 2, this.from_switch_webview);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.from_side_menu);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.compact);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 256, this.fullscreen);
        this.flags = flag4;
        boolean z3 = false;
        if (this.url != null) {
            z = true;
        } else {
            z = false;
        }
        int flag5 = TLObject.setFlag(flag4, 8, z);
        this.flags = flag5;
        if (this.start_param != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag6 = TLObject.setFlag(flag5, 16, z2);
        this.flags = flag6;
        if (this.theme_params != null) {
            z3 = true;
        }
        int flag7 = TLObject.setFlag(flag6, 1, z3);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        this.bot.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.start_param);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.platform);
    }
}
