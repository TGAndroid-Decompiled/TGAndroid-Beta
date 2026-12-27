package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_aicompose;
public final class q3c extends TLObject {
    public boolean emojify;
    private int flags;
    public boolean proofread;
    public String to_lang;
    public TL_aicompose.InputAiComposeTone tone;

    public static q3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1474231824 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (q3c) TLObject.TLdeserialize("inputAiComposeStyle", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "inputAiComposeStyle";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.emojify = TLObject.hasFlag(readInt32, 4);
        this.proofread = TLObject.hasFlag(this.flags, 8);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.tone = TL_aicompose.InputAiComposeTone.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.to_lang = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1474231824);
        int flag = TLObject.setFlag(this.flags, 4, this.emojify);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.proofread);
        this.flags = flag2;
        boolean z2 = false;
        if (this.tone != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 1, z);
        this.flags = flag3;
        if (this.to_lang != null) {
            z2 = true;
        }
        int flag4 = TLObject.setFlag(flag3, 2, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.tone.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.to_lang);
        }
    }
}
