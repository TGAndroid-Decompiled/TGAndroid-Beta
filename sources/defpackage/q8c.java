package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class q8c extends h8c {
    public ArrayList<byte[]> file_hash;
    public String text;
    public TLRPC.SecureValueType type;

    @Override
    public final String getName() {
        return "secureValueErrorTranslationFiles";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = TLRPC.SecureValueType.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.file_hash = Vector.deserializeByteArray(inputSerializedData, z);
        this.text = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(878931416);
        this.type.serializeToStream(outputSerializedData);
        Vector.serializeByteArray(outputSerializedData, this.file_hash);
        outputSerializedData.writeString(this.text);
    }
}
