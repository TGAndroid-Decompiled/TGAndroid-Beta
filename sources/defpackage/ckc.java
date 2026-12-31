package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class ckc extends bkc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        String readString = inputSerializedData.readString(z);
        ?? urcVar = new urc();
        urcVar.text_plain = readString;
        this.author = urcVar;
        this.published_date = inputSerializedData.readInt32(z);
    }
}
