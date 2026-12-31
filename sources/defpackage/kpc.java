package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class kpc extends hpc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z) & (-6145);
        this.flags = readInt32;
        this.closed = TLObject.hasFlag(readInt32, 1);
        this.public_voters = TLObject.hasFlag(this.flags, 2);
        this.multiple_choice = TLObject.hasFlag(this.flags, 4);
        this.quiz = TLObject.hasFlag(this.flags, 8);
        this.open_answers = TLObject.hasFlag(this.flags, 64);
        this.revoting_disabled = TLObject.hasFlag(this.flags, 128);
        this.shuffle_answers = TLObject.hasFlag(this.flags, 256);
        this.hide_results_until_close = TLObject.hasFlag(this.flags, 512);
        this.creator = TLObject.hasFlag(this.flags, 1024);
        this.question = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.answers = Vector.deserialize(inputSerializedData, new v8f((byte) 7), z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.close_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.close_date = inputSerializedData.readInt32(z);
        }
        this.hash = inputSerializedData.readInt64(z);
    }
}
