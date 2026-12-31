package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class j3c extends i3c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z) & (-13);
        this.poll = soc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            ArrayList<byte[]> deserializeByteArray = Vector.deserializeByteArray(inputSerializedData, z);
            ArrayList<Integer> arrayList = new ArrayList<>(deserializeByteArray.size());
            int size = deserializeByteArray.size();
            int i = 0;
            while (i < size) {
                byte[] bArr = deserializeByteArray.get(i);
                i++;
                arrayList.add(Integer.valueOf(bArr[0] - 48));
            }
            this.correct_answers = arrayList;
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.solution = inputSerializedData.readString(z);
            this.solution_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
    }
}
