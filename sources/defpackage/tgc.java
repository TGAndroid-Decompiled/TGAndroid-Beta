package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class tgc extends sgc {
    public final byte a;

    public tgc(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.date = 0;
                return;
            default:
                this.date = 0;
                return;
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-5);
                this.flags = readInt32;
                this.big = TLObject.hasFlag(readInt32, 1);
                this.unread = TLObject.hasFlag(this.flags, 2);
                this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                String readString = inputSerializedData.readString(z);
                ?? tLObject = new TLObject();
                tLObject.emoticon = readString;
                this.reaction = tLObject;
                return;
            default:
                int readInt322 = inputSerializedData.readInt32(z) & (-5);
                this.flags = readInt322;
                this.big = TLObject.hasFlag(readInt322, 1);
                this.unread = TLObject.hasFlag(this.flags, 2);
                this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.reaction = qqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                return;
        }
    }
}
