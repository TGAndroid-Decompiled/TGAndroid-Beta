package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class gi5 {
    public static final gi5 d;
    public static final gi5 e;
    public static final gi5 f;
    public static final gi5 h;
    public static final gi5 n;
    public static final gi5 r;
    public static final gi5 s;
    public static final gi5 w;
    public static final gi5 x;
    public static final gi5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        gi5 gi5Var = new gi5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = gi5Var;
        gi5 gi5Var2 = new gi5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = gi5Var2;
        gi5 gi5Var3 = new gi5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = gi5Var3;
        gi5 gi5Var4 = new gi5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = gi5Var4;
        gi5 gi5Var5 = new gi5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = gi5Var5;
        gi5 gi5Var6 = new gi5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = gi5Var6;
        gi5 gi5Var7 = new gi5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = gi5Var7;
        gi5 gi5Var8 = new gi5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = gi5Var8;
        gi5 gi5Var9 = new gi5();
        x = gi5Var9;
        y = new gi5[]{gi5Var, gi5Var2, gi5Var3, gi5Var4, gi5Var5, gi5Var6, gi5Var7, gi5Var8, gi5Var9};
    }

    public gi5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static gi5 valueOf(String str) {
        return (gi5) Enum.valueOf(gi5.class, str);
    }

    public static gi5[] values() {
        return (gi5[]) y.clone();
    }

    public final void a() {
        ye7.f1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences f1 = ye7.f1();
        String str = this.a;
        ye7.f1().edit().putInt(str, f1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (ye7.f1().getInt(this.a, 0) < this.b) {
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

    public gi5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
