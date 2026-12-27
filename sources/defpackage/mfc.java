package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class mfc extends x9c {
    private int flags;
    public int msg_id;
    public TLRPC.Peer peer;
    public boolean pending;
    public String text;
    public ArrayList<TLRPC.TL_transcriptionTimestamp> timestamps;
    public long transcription_id;

    @Override
    public final String getName() {
        return "updateTranscribedAudio";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.pending = TLObject.hasFlag(readInt32, 1);
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.transcription_id = inputSerializedData.readInt64(z);
        this.text = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.timestamps = Vector.deserialize(inputSerializedData, new akd((byte) 6), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-272964338);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.pending);
        this.flags = flag;
        if (this.timestamps == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt64(this.transcription_id);
        outputSerializedData.writeString(this.text);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.timestamps);
        }
    }
}
