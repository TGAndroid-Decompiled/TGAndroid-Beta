package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jad extends TLMethod {
    public int button_id;
    public int flags;
    public String in_app_origin;
    public int msg_id;
    public TLRPC.InputPeer peer;
    public String url;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.UrlAuthResult.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.requestUrlAuth";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1991456356);
        int i = this.flags;
        boolean z2 = false;
        if (this.url != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 4, z);
        this.flags = flag;
        if (this.in_app_origin != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 8, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.msg_id);
            outputSerializedData.writeInt32(this.button_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.in_app_origin);
        }
    }
}
