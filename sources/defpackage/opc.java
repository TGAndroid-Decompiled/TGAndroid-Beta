package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
public final class opc extends TLObject {
    public String boost_url;
    public int boosts;
    public int current_level_boosts;
    private int flags;
    public int gift_boosts;
    public int level;
    public boolean my_boost;
    public ArrayList<Integer> my_boost_slots;
    public int next_level_boosts;
    public l9c premium_audience;
    public ArrayList<TL_stories.PrepaidGiveaway> prepaid_giveaways;

    @Override
    public final String getName() {
        return "premium.boostsStatus";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.my_boost = TLObject.hasFlag(readInt32, 4);
        this.level = inputSerializedData.readInt32(z);
        this.current_level_boosts = inputSerializedData.readInt32(z);
        this.boosts = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.gift_boosts = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_level_boosts = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (-875679776 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.premium_audience = (l9c) TLObject.TLdeserialize("statsPercentValue", tLObject, inputSerializedData, readInt322, z);
        }
        this.boost_url = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.prepaid_giveaways = Vector.deserialize(inputSerializedData, new npc((byte) 0), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.my_boost_slots = Vector.deserializeInt(inputSerializedData, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1230586490);
        int i = this.flags;
        if (this.premium_audience != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 2, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.level);
        outputSerializedData.writeInt32(this.current_level_boosts);
        outputSerializedData.writeInt32(this.boosts);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.gift_boosts);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.next_level_boosts);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.premium_audience.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.boost_url);
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.prepaid_giveaways);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serializeInt(outputSerializedData, this.my_boost_slots);
        }
    }
}
