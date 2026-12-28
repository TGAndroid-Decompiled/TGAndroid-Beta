package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class h8e extends TLMethod {
    public byte[] block;
    public h4c call;
    public int flags;
    public String invite_hash;
    public p5c join_as;
    public boolean muted;
    public vxb params;
    public byte[] public_key;
    public boolean video_stopped;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.joinGroupCall";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1883951017);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.muted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.video_stopped);
        this.flags = flag2;
        if (this.invite_hash == null) {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.call.serializeToStream(outputSerializedData);
        this.join_as.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.invite_hash);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeBytes(this.public_key);
            outputSerializedData.writeByteArray(this.block);
        }
        this.params.serializeToStream(outputSerializedData);
    }
}
