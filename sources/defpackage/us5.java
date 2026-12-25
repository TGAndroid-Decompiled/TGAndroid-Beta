package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class us5 {
    public static final us5 d;
    public static final us5 e;
    public static final us5 f;
    public static final us5 h;
    public static final us5 n;
    public static final us5 r;
    public static final us5 s;
    public static final us5 w;
    public static final us5 x;
    public static final us5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        us5 us5Var = new us5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = us5Var;
        us5 us5Var2 = new us5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = us5Var2;
        us5 us5Var3 = new us5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = us5Var3;
        us5 us5Var4 = new us5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = us5Var4;
        us5 us5Var5 = new us5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = us5Var5;
        us5 us5Var6 = new us5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = us5Var6;
        us5 us5Var7 = new us5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = us5Var7;
        us5 us5Var8 = new us5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = us5Var8;
        us5 us5Var9 = new us5();
        x = us5Var9;
        y = new us5[]{us5Var, us5Var2, us5Var3, us5Var4, us5Var5, us5Var6, us5Var7, us5Var8, us5Var9};
    }

    public us5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static us5 valueOf(String str) {
        return (us5) Enum.valueOf(us5.class, str);
    }

    public static us5[] values() {
        return (us5[]) y.clone();
    }

    public final void a() {
        cq7.g1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences g1 = cq7.g1();
        String str = this.a;
        cq7.g1().edit().putInt(str, g1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (cq7.g1().getInt(this.a, 0) < this.b) {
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

    public us5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
