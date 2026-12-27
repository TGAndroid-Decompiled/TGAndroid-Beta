package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kad extends TLMethod {
    public TLRPC.InputUser bot;
    public boolean compact;
    private int flags;
    public boolean from_bot_menu;
    public boolean fullscreen;
    public TLRPC.InputPeer peer;
    public String platform;
    public TLRPC.InputReplyTo reply_to;
    public TLRPC.InputPeer send_as;
    public boolean silent;
    public String start_param;
    public l2c theme_params;
    public String url;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_webViewResultUrl.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.requestWebView";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        outputSerializedData.writeInt32(647873217);
        int flag = TLObject.setFlag(this.flags, 16, this.from_bot_menu);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.silent);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.compact);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 256, this.fullscreen);
        this.flags = flag4;
        boolean z5 = false;
        if (this.url != null) {
            z = true;
        } else {
            z = false;
        }
        int flag5 = TLObject.setFlag(flag4, 2, z);
        this.flags = flag5;
        if (this.start_param != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag6 = TLObject.setFlag(flag5, 8, z2);
        this.flags = flag6;
        if (this.theme_params != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag7 = TLObject.setFlag(flag6, 4, z3);
        this.flags = flag7;
        if (this.reply_to != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag8 = TLObject.setFlag(flag7, 1, z4);
        this.flags = flag8;
        if (this.send_as != null) {
            z5 = true;
        }
        int flag9 = TLObject.setFlag(flag8, 8192, z5);
        this.flags = flag9;
        outputSerializedData.writeInt32(flag9);
        this.peer.serializeToStream(outputSerializedData);
        this.bot.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.start_param);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.platform);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.send_as.serializeToStream(outputSerializedData);
        }
    }
}
