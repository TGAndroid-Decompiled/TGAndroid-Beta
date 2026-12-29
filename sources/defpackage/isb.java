package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class isb extends TLObject {
    public static final int a = 0;
    public int api_id;
    public String app_name;
    public String app_version;
    public boolean call_requests_disabled;
    public String country;
    public boolean current;
    public int date_active;
    public int date_created;
    public String device_model;
    public boolean encrypted_requests_disabled;
    public int flags;
    public long hash;
    public String ip;
    public boolean official_app;
    public boolean password_pending;
    public String platform;
    public String region;
    public boolean sim_bind_primary;
    public String system_version;
    public boolean unconfirmed;

    @Override
    public final String getName() {
        return "authorization";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.current = TLObject.hasFlag(readInt32, 1);
        this.official_app = TLObject.hasFlag(this.flags, 2);
        this.password_pending = TLObject.hasFlag(this.flags, 4);
        this.encrypted_requests_disabled = TLObject.hasFlag(this.flags, 8);
        this.call_requests_disabled = TLObject.hasFlag(this.flags, 16);
        this.unconfirmed = TLObject.hasFlag(this.flags, 32);
        this.sim_bind_primary = TLObject.hasFlag(this.flags, 64);
        this.hash = inputSerializedData.readInt64(z);
        this.device_model = inputSerializedData.readString(z);
        this.platform = inputSerializedData.readString(z);
        this.system_version = inputSerializedData.readString(z);
        this.api_id = inputSerializedData.readInt32(z);
        this.app_name = inputSerializedData.readString(z);
        this.app_version = inputSerializedData.readString(z);
        this.date_created = inputSerializedData.readInt32(z);
        this.date_active = inputSerializedData.readInt32(z);
        this.ip = inputSerializedData.readString(z);
        this.country = inputSerializedData.readString(z);
        this.region = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1392388579);
        int flag = TLObject.setFlag(this.flags, 1, this.current);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.official_app);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.password_pending);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.encrypted_requests_disabled);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.call_requests_disabled);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.unconfirmed);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 64, this.sim_bind_primary);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        outputSerializedData.writeInt64(this.hash);
        outputSerializedData.writeString(this.device_model);
        outputSerializedData.writeString(this.platform);
        outputSerializedData.writeString(this.system_version);
        outputSerializedData.writeInt32(this.api_id);
        outputSerializedData.writeString(this.app_name);
        outputSerializedData.writeString(this.app_version);
        outputSerializedData.writeInt32(this.date_created);
        outputSerializedData.writeInt32(this.date_active);
        outputSerializedData.writeString(this.ip);
        outputSerializedData.writeString(this.country);
        outputSerializedData.writeString(this.region);
    }
}
