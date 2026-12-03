package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class m4d extends TLObject {
    public final ArrayList a = new ArrayList();

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        for (int i = 0; i < readInt32; i++) {
            n4d n4dVar = new n4d();
            n4dVar.readParams(inputSerializedData, z);
            if (!TextUtils.isEmpty(n4dVar.b)) {
                this.a.add(n4dVar);
            } else {
                return;
            }
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        ArrayList arrayList = this.a;
        outputSerializedData.writeInt32(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            ((n4d) arrayList.get(i)).serializeToStream(outputSerializedData);
        }
    }
}
