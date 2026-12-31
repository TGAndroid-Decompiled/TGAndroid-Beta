package defpackage;

import org.telegram.tgnet.TLObject;
public abstract class glb extends TLObject {
    public static final int a = 0;
    public int date;
    public int expires;
    public boolean gift;
    public boolean giveaway;
    public int giveaway_msg_id;
    public String id;
    public int multiplier;
    public long stars;
    public boolean unclaimed;
    public String used_gift_slug;
    public long user_id = -1;
}
