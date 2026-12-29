package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.tl.TL_iv;
public final class dkc extends ckc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = TL_iv.RichText.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
