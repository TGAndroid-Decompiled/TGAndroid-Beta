package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class ps5 {
    public static final ps5 d;
    public static final ps5 e;
    public static final ps5 f;
    public static final ps5 h;
    public static final ps5 n;
    public static final ps5 r;
    public static final ps5 s;
    public static final ps5 w;
    public static final ps5 x;
    public static final ps5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        ps5 ps5Var = new ps5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = ps5Var;
        ps5 ps5Var2 = new ps5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = ps5Var2;
        ps5 ps5Var3 = new ps5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = ps5Var3;
        ps5 ps5Var4 = new ps5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = ps5Var4;
        ps5 ps5Var5 = new ps5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = ps5Var5;
        ps5 ps5Var6 = new ps5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = ps5Var6;
        ps5 ps5Var7 = new ps5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = ps5Var7;
        ps5 ps5Var8 = new ps5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = ps5Var8;
        ps5 ps5Var9 = new ps5();
        x = ps5Var9;
        y = new ps5[]{ps5Var, ps5Var2, ps5Var3, ps5Var4, ps5Var5, ps5Var6, ps5Var7, ps5Var8, ps5Var9};
    }

    public ps5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static ps5 valueOf(String str) {
        return (ps5) Enum.valueOf(ps5.class, str);
    }

    public static ps5[] values() {
        return (ps5[]) y.clone();
    }

    public final void a() {
        kq7.g1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences g1 = kq7.g1();
        String str = this.a;
        kq7.g1().edit().putInt(str, g1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (kq7.g1().getInt(this.a, 0) < this.b) {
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

    public ps5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
