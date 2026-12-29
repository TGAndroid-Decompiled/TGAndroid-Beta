package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class e0c extends TLObject {
    public static final int a = 0;
    public boolean cdn;
    private int flags;
    public int id;
    public String ip_address;
    public boolean ipv6;
    public boolean isStatic;
    public boolean media_only;
    public int port;
    public byte[] secret;
    public boolean tcpo_only;
    public boolean this_port_only;

    @Override
    public final String getName() {
        return "dcOption";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.ipv6 = TLObject.hasFlag(readInt32, 1);
        this.media_only = TLObject.hasFlag(this.flags, 2);
        this.tcpo_only = TLObject.hasFlag(this.flags, 4);
        this.cdn = TLObject.hasFlag(this.flags, 8);
        this.isStatic = TLObject.hasFlag(this.flags, 16);
        this.this_port_only = TLObject.hasFlag(this.flags, 32);
        this.id = inputSerializedData.readInt32(z);
        this.ip_address = inputSerializedData.readString(z);
        this.port = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.secret = inputSerializedData.readByteArray(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(414687501);
        int flag = TLObject.setFlag(this.flags, 1, this.ipv6);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.media_only);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.tcpo_only);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.cdn);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.isStatic);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.this_port_only);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.ip_address);
        outputSerializedData.writeInt32(this.port);
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeByteArray(this.secret);
        }
    }
}
