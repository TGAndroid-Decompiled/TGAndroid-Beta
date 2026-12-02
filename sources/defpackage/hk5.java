package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class hk5 {
    public static final hk5 d;
    public static final hk5 e;
    public static final hk5 f;
    public static final hk5 h;
    public static final hk5 n;
    public static final hk5 r;
    public static final hk5 s;
    public static final hk5 w;
    public static final hk5 x;
    public static final hk5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        hk5 hk5Var = new hk5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = hk5Var;
        hk5 hk5Var2 = new hk5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = hk5Var2;
        hk5 hk5Var3 = new hk5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = hk5Var3;
        hk5 hk5Var4 = new hk5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = hk5Var4;
        hk5 hk5Var5 = new hk5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = hk5Var5;
        hk5 hk5Var6 = new hk5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = hk5Var6;
        hk5 hk5Var7 = new hk5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = hk5Var7;
        hk5 hk5Var8 = new hk5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = hk5Var8;
        hk5 hk5Var9 = new hk5();
        x = hk5Var9;
        y = new hk5[]{hk5Var, hk5Var2, hk5Var3, hk5Var4, hk5Var5, hk5Var6, hk5Var7, hk5Var8, hk5Var9};
    }

    public hk5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static hk5 valueOf(String str) {
        return (hk5) Enum.valueOf(hk5.class, str);
    }

    public static hk5[] values() {
        return (hk5[]) y.clone();
    }

    public final void a() {
        zg7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = zg7.e1();
        String str = this.a;
        zg7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (zg7.e1().getInt(this.a, 0) < this.b) {
            float f2 = this.c;
            if (f2 < 1.0f) {
                if (f2 > 0.0f && Utilities.c.nextFloat() < f2) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public hk5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
