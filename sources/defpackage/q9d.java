package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class q9d extends p9d {
    public int expires;
    public o9d terms_of_service;

    @Override
    public final String getName() {
        return "help.termsOfServiceUpdate";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.expires = inputSerializedData.readInt32(z);
        this.terms_of_service = o9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(686618977);
        outputSerializedData.writeInt32(this.expires);
        this.terms_of_service.serializeToStream(outputSerializedData);
    }
}
