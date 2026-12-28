package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class pzc extends mzc {
    public qzc bot;
    public String browser;
    public String domain;
    public int flags;
    public String ip;
    public boolean is_app;
    public ArrayList<String> match_codes;
    public boolean match_codes_first;
    public String platform;
    public String region;
    public boolean request_phone_number;
    public boolean request_wallet;
    public boolean request_write_access;
    public String tc_client_id;
    public long tc_session_id;
    public long user_id_hint;
    public String verified_app_name;

    @Override
    public final String getName() {
        return "urlAuthResultRequest";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.request_write_access = TLObject.hasFlag(readInt32, 1);
        this.request_phone_number = TLObject.hasFlag(this.flags, 2);
        this.match_codes_first = TLObject.hasFlag(this.flags, 32);
        this.is_app = TLObject.hasFlag(this.flags, 64);
        this.request_wallet = TLObject.hasFlag(this.flags, 256);
        this.bot = qzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.domain = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.browser = inputSerializedData.readString(z);
            this.platform = inputSerializedData.readString(z);
            this.ip = inputSerializedData.readString(z);
            this.region = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.match_codes = Vector.deserializeString(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.user_id_hint = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.verified_app_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.tc_session_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.tc_client_id = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1110810265);
        int flag = TLObject.setFlag(this.flags, 1, this.request_write_access);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.request_phone_number);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.match_codes_first);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 64, this.is_app);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 256, this.request_wallet);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.domain);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.browser);
            outputSerializedData.writeString(this.platform);
            outputSerializedData.writeString(this.ip);
            outputSerializedData.writeString(this.region);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serializeString(outputSerializedData, this.match_codes);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.user_id_hint);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.verified_app_name);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeInt64(this.tc_session_id);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeString(this.tc_client_id);
        }
    }
}
