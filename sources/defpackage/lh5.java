package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class lh5 {
    public static final lh5 d;
    public static final lh5 e;
    public static final lh5 f;
    public static final lh5 h;
    public static final lh5 n;
    public static final lh5 r;
    public static final lh5 s;
    public static final lh5 w;
    public static final lh5 x;
    public static final lh5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        lh5 lh5Var = new lh5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = lh5Var;
        lh5 lh5Var2 = new lh5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = lh5Var2;
        lh5 lh5Var3 = new lh5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = lh5Var3;
        lh5 lh5Var4 = new lh5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = lh5Var4;
        lh5 lh5Var5 = new lh5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = lh5Var5;
        lh5 lh5Var6 = new lh5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = lh5Var6;
        lh5 lh5Var7 = new lh5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = lh5Var7;
        lh5 lh5Var8 = new lh5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = lh5Var8;
        lh5 lh5Var9 = new lh5();
        x = lh5Var9;
        y = new lh5[]{lh5Var, lh5Var2, lh5Var3, lh5Var4, lh5Var5, lh5Var6, lh5Var7, lh5Var8, lh5Var9};
    }

    public lh5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static lh5 valueOf(String str) {
        return (lh5) Enum.valueOf(lh5.class, str);
    }

    public static lh5[] values() {
        return (lh5[]) y.clone();
    }

    public final void a() {
        ce7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = ce7.e1();
        String str = this.a;
        ce7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (ce7.e1().getInt(this.a, 0) < this.b) {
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

    public lh5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
