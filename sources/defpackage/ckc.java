package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ckc extends bkc {
    public ArrayList<TLRPC.TL_help_country> countries;
    public int hash;

    @Override
    public final String getName() {
        return "help.countriesList";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.countries = Vector.deserialize(inputSerializedData, new fjc((byte) 4), z);
        this.hash = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2016381538);
        Vector.serialize(outputSerializedData, this.countries);
        outputSerializedData.writeInt32(this.hash);
    }
}
