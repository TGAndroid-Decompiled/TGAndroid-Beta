package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class c4e extends TLMethod {
    public int flags;
    public p5c peer;
    public String ref;
    public String to_lang;
    public String tone;
    public ArrayList<Integer> id = new ArrayList<>();
    public ArrayList<TLRPC.TL_textWithEntities> text = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ied iedVar;
        if (870003448 != i) {
            iedVar = null;
        } else {
            iedVar = new ied();
        }
        return (ied) TLObject.TLdeserialize("messages.translateResult", iedVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.translateText";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-164244753);
        int i = this.flags;
        boolean z2 = false;
        if (this.tone != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 4, z);
        this.flags = flag;
        if (this.ref != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 8, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer.serializeToStream(outputSerializedData);
            Vector.serializeInt(outputSerializedData, this.id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.text);
        }
        outputSerializedData.writeString(this.to_lang);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.tone);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.ref);
        }
    }
}
