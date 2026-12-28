package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class qid extends oid {
    public int dc_id;
    public byte[] encryption_iv;
    public byte[] encryption_key;
    public ArrayList<o0c> file_hashes;
    public byte[] file_token;

    @Override
    public final String getName() {
        return "upload.fileCdnRedirect";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.dc_id = inputSerializedData.readInt32(z);
        this.file_token = inputSerializedData.readByteArray(z);
        this.encryption_key = inputSerializedData.readByteArray(z);
        this.encryption_iv = inputSerializedData.readByteArray(z);
        this.file_hashes = Vector.deserialize(inputSerializedData, new dhd((byte) 8), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-242427324);
        outputSerializedData.writeInt32(this.dc_id);
        outputSerializedData.writeByteArray(this.file_token);
        outputSerializedData.writeByteArray(this.encryption_key);
        outputSerializedData.writeByteArray(this.encryption_iv);
        Vector.serialize(outputSerializedData, this.file_hashes);
    }
}
