package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class cne extends TLMethod {
    public c0c channel;
    public aqb filter;
    private int flags;
    public boolean force;
    public int limit;
    public int pts;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qtd qtdVar;
        if (i != -761405123) {
            if (i != 364083073) {
                if (i != 1041346555) {
                    qtdVar = null;
                } else {
                    qtdVar = new qtd();
                }
            } else {
                qtdVar = new qtd();
            }
        } else {
            qtdVar = new qtd();
        }
        return (qtd) TLObject.TLdeserialize("updates.ChannelDifference", qtdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "updates.getChannelDifference";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(51854712);
        int flag = TLObject.setFlag(this.flags, 1, this.force);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
        ((bqb) this.filter).getClass();
        outputSerializedData.writeInt32(-1798033689);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.limit);
    }
}
