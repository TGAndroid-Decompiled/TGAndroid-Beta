package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class v0e extends TLMethod {
    public boolean exclude_pinned;
    public int flags;
    public int folder_id;
    public long hash;
    public int limit;
    public int offset_date;
    public int offset_id;
    public g8c offset_peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ydd yddVar;
        if (i != -780898236) {
            if (i != -253500010) {
                if (i != 771611027) {
                    yddVar = null;
                } else {
                    yddVar = new ydd();
                }
            } else {
                yddVar = new ydd();
            }
        } else {
            yddVar = new ydd();
        }
        return (ydd) TLObject.TLdeserialize("messages.Dialogs", yddVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getDialogs";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1594569905);
        int flag = TLObject.setFlag(this.flags, 1, this.exclude_pinned);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        outputSerializedData.writeInt32(this.offset_date);
        outputSerializedData.writeInt32(this.offset_id);
        this.offset_peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
