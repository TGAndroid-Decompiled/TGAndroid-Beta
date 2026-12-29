package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class nmc extends gmc {
    public static final int constructor = -1771164225;

    @Override
    public String getName() {
        return "poll";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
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
        this.subscribers_only = TLObject.hasFlag(this.flags, 2048);
        this.question = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.answers = Vector.deserialize(inputSerializedData, new cze((byte) 9), z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.close_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.close_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.countries_iso2 = Vector.deserializeString(inputSerializedData, z);
        }
        this.hash = inputSerializedData.readInt64(z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1771164225);
        outputSerializedData.writeInt64(this.id);
        int flag = TLObject.setFlag(this.flags, 1, this.closed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.public_voters);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.multiple_choice);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.quiz);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 64, this.open_answers);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.revoting_disabled);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 256, this.shuffle_answers);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 512, this.hide_results_until_close);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 1024, this.creator);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 2048, this.subscribers_only);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
        this.question.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.answers);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.close_period);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.close_date);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            Vector.serializeString(outputSerializedData, this.countries_iso2);
        }
        outputSerializedData.writeInt64(this.hash);
    }
}
