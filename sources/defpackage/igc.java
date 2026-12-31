package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class igc extends hgc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.poll = soc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.results = apc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
