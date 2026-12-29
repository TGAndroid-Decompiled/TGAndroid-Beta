package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ahd extends TLObject {
    public int flags;
    public boolean pending;
    public String text;
    public ArrayList<qvc> timestamps;
    public long transcription_id;
    public int trial_remains_num;
    public int trial_remains_until_date;

    @Override
    public final String getName() {
        return "messages.transcribedAudio";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.pending = TLObject.hasFlag(readInt32, 1);
        this.transcription_id = inputSerializedData.readInt64(z);
        this.text = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.trial_remains_num = inputSerializedData.readInt32(z);
            this.trial_remains_until_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.timestamps = Vector.deserialize(inputSerializedData, new nfe((byte) 16), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(523819625);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.pending);
        this.flags = flag;
        if (this.timestamps == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 4, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.transcription_id);
        outputSerializedData.writeString(this.text);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.trial_remains_num);
            outputSerializedData.writeInt32(this.trial_remains_until_date);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.timestamps);
        }
    }
}
