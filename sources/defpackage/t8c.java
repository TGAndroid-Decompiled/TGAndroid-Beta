package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class t8c extends m8c {
    public long amount;
    public p5c boost_peer;
    public String currency;
    public int flags;
    public boolean only_new_subscribers;
    public String prize_description;
    public long random_id;
    public long stars;
    public int until_date;
    public int users;
    public boolean winners_are_visible;
    public ArrayList<p5c> additional_peers = new ArrayList<>();
    public ArrayList<String> countries_iso2 = new ArrayList<>();

    @Override
    public final String getName() {
        return "inputStorePaymentStarsGiveaway";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.only_new_subscribers = TLObject.hasFlag(readInt32, 1);
        this.winners_are_visible = TLObject.hasFlag(this.flags, 8);
        this.stars = inputSerializedData.readInt64(z);
        this.boost_peer = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.additional_peers = Vector.deserialize(inputSerializedData, new wbe((byte) 9), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.countries_iso2 = Vector.deserializeString(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.prize_description = inputSerializedData.readString(z);
        }
        this.random_id = inputSerializedData.readInt64(z);
        this.until_date = inputSerializedData.readInt32(z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
        this.users = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1964968186);
        int flag = TLObject.setFlag(this.flags, 1, this.only_new_subscribers);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.winners_are_visible);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.stars);
        this.boost_peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.additional_peers);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serializeString(outputSerializedData, this.countries_iso2);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.prize_description);
        }
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeInt32(this.until_date);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeInt32(this.users);
    }
}
