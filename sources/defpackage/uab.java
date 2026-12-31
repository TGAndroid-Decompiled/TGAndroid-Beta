package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uab extends TLObject {
    public final e0d a;
    public int b;

    public uab(e0d e0dVar) {
        int i;
        int i2;
        this.b = 0;
        this.a = e0dVar;
        boolean z = e0dVar.translated;
        this.b = z ? 1 : 0;
        if (e0dVar.detectedLng != null) {
            i = 2;
        } else {
            i = 0;
        }
        int i3 = (z ? 1 : 0) + i;
        this.b = i3;
        if (e0dVar.translatedText != null) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        int i4 = i3 + i2;
        this.b = i4;
        this.b = i4 + (e0dVar.translatedLng != null ? 8 : 0);
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        boolean z2 = true;
        int readInt32 = inputSerializedData.readInt32(true);
        this.b = readInt32;
        if ((readInt32 & 1) == 0) {
            z2 = false;
        }
        e0d e0dVar = this.a;
        e0dVar.translated = z2;
        if ((readInt32 & 2) != 0) {
            e0dVar.detectedLng = inputSerializedData.readString(z);
        }
        if ((this.b & 4) != 0) {
            e0dVar.translatedText = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((this.b & 8) != 0) {
            e0dVar.translatedLng = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1);
        outputSerializedData.writeInt32(this.b);
        int i = this.b & 2;
        e0d e0dVar = this.a;
        if (i != 0) {
            outputSerializedData.writeString(e0dVar.detectedLng);
        }
        if ((this.b & 4) != 0) {
            e0dVar.translatedText.serializeToStream(outputSerializedData);
        }
        if ((this.b & 8) != 0) {
            outputSerializedData.writeString(e0dVar.translatedLng);
        }
    }
}
