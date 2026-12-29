package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class lbd extends kbd {
    public ArrayList<nbd> countries;
    public int hash;

    @Override
    public final String getName() {
        return "help.countriesList";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.countries = Vector.deserialize(inputSerializedData, new u9d((byte) 11), z);
        this.hash = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2016381538);
        Vector.serialize(outputSerializedData, this.countries);
        outputSerializedData.writeInt32(this.hash);
    }
}
