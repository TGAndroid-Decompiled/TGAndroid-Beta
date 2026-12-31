package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class akc extends zjc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.audio_id = inputSerializedData.readInt64(z);
        this.caption = qbi.a(urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
    }
}
