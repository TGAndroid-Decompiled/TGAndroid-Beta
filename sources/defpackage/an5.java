package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class an5 {
    public static final an5 d;
    public static final an5 e;
    public static final an5 f;
    public static final an5 h;
    public static final an5 n;
    public static final an5 r;
    public static final an5 s;
    public static final an5 w;
    public static final an5 x;
    public static final an5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        an5 an5Var = new an5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = an5Var;
        an5 an5Var2 = new an5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = an5Var2;
        an5 an5Var3 = new an5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = an5Var3;
        an5 an5Var4 = new an5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = an5Var4;
        an5 an5Var5 = new an5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = an5Var5;
        an5 an5Var6 = new an5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = an5Var6;
        an5 an5Var7 = new an5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = an5Var7;
        an5 an5Var8 = new an5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = an5Var8;
        an5 an5Var9 = new an5();
        x = an5Var9;
        y = new an5[]{an5Var, an5Var2, an5Var3, an5Var4, an5Var5, an5Var6, an5Var7, an5Var8, an5Var9};
    }

    public an5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static an5 valueOf(String str) {
        return (an5) Enum.valueOf(an5.class, str);
    }

    public static an5[] values() {
        return (an5[]) y.clone();
    }

    public final void a() {
        gj7.g1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences g1 = gj7.g1();
        String str = this.a;
        gj7.g1().edit().putInt(str, g1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (gj7.g1().getInt(this.a, 0) < this.b) {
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

    public an5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
