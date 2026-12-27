package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
public final class v3d extends TLMethod {
    public boolean emojify;
    private int flags;
    public boolean proofread;
    public TLRPC.TL_textWithEntities text;
    public TL_aicompose.InputAiComposeTone tone;
    public String translate_to_lang;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1864913414 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (klc) TLObject.TLdeserialize("messages.composedMessageWithAI", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.composeMessageWithAI";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-622017143);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.proofread);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.emojify);
        this.flags = flag2;
        if (this.translate_to_lang != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z);
        this.flags = flag3;
        if (this.tone == null) {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 4, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.text.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.translate_to_lang);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.tone.serializeToStream(outputSerializedData);
        }
    }
}
