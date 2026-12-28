package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class n7c extends TLObject {
    public static final int a = 0;
    public int active_subscription_count;
    public int background_seconds;
    public int cached_state_age_seconds;
    public int check_duration_ms;
    public int client_date;
    public String code_entry;
    public String correlation_id;
    public String event_id;
    public int flags;
    public String last_server_outcome;
    public int local_bound_subscription_id;
    public String network;
    public String reason;
    public String retriever_error;
    public String retriever_result;
    public q7c sim;
    public boolean sim_changed;
    public boolean sim_present;
    public ArrayList<o7c> subscriptions;
    public String trigger;
    public String ui_event;

    @Override
    public final String getName() {
        return "inputSimBindDiagnosticEvent";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.sim_present = TLObject.hasFlag(readInt32, 2048);
        this.sim_changed = TLObject.hasFlag(this.flags, 4096);
        this.event_id = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.correlation_id = inputSerializedData.readString(z);
        }
        this.trigger = inputSerializedData.readString(z);
        this.network = inputSerializedData.readString(z);
        this.client_date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.subscriptions = Vector.deserialize(inputSerializedData, new dpb((byte) 12), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.active_subscription_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.background_seconds = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.check_duration_ms = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reason = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.ui_event = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.local_bound_subscription_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.code_entry = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.retriever_result = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.retriever_error = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.cached_state_age_seconds = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.last_server_outcome = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (-1435250689 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.sim = (q7c) TLObject.TLdeserialize("inputSimInfo", tLObject, inputSerializedData, readInt322, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        outputSerializedData.writeInt32(-900221194);
        int flag = TLObject.setFlag(this.flags, 2048, this.sim_present);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4096, this.sim_changed);
        this.flags = flag2;
        boolean z9 = false;
        if (this.correlation_id != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 16384, z);
        this.flags = flag3;
        if (this.subscriptions != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 1, z2);
        this.flags = flag4;
        if (this.reason != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 16, z3);
        this.flags = flag5;
        if (this.ui_event != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag6 = TLObject.setFlag(flag5, 32, z4);
        this.flags = flag6;
        if (this.code_entry != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        int flag7 = TLObject.setFlag(flag6, 128, z5);
        this.flags = flag7;
        if (this.retriever_result != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        int flag8 = TLObject.setFlag(flag7, 256, z6);
        this.flags = flag8;
        if (this.retriever_error != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        int flag9 = TLObject.setFlag(flag8, 32768, z7);
        this.flags = flag9;
        if (this.last_server_outcome != null) {
            z8 = true;
        } else {
            z8 = false;
        }
        int flag10 = TLObject.setFlag(flag9, 1024, z8);
        this.flags = flag10;
        if (this.sim != null) {
            z9 = true;
        }
        int flag11 = TLObject.setFlag(flag10, 8192, z9);
        this.flags = flag11;
        outputSerializedData.writeInt32(flag11);
        outputSerializedData.writeString(this.event_id);
        if (TLObject.hasFlag(this.flags, 16384)) {
            outputSerializedData.writeString(this.correlation_id);
        }
        outputSerializedData.writeString(this.trigger);
        outputSerializedData.writeString(this.network);
        outputSerializedData.writeInt32(this.client_date);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.subscriptions);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.active_subscription_count);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.background_seconds);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.check_duration_ms);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.reason);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.ui_event);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.local_bound_subscription_id);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.code_entry);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeString(this.retriever_result);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeString(this.retriever_error);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeInt32(this.cached_state_age_seconds);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeString(this.last_server_outcome);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.sim.serializeToStream(outputSerializedData);
        }
    }
}
