package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class cn5 {
    public static final cn5 d;
    public static final cn5 e;
    public static final cn5 f;
    public static final cn5 h;
    public static final cn5 n;
    public static final cn5 r;
    public static final cn5 s;
    public static final cn5 w;
    public static final cn5 x;
    public static final cn5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        cn5 cn5Var = new cn5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = cn5Var;
        cn5 cn5Var2 = new cn5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = cn5Var2;
        cn5 cn5Var3 = new cn5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = cn5Var3;
        cn5 cn5Var4 = new cn5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = cn5Var4;
        cn5 cn5Var5 = new cn5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = cn5Var5;
        cn5 cn5Var6 = new cn5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = cn5Var6;
        cn5 cn5Var7 = new cn5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = cn5Var7;
        cn5 cn5Var8 = new cn5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = cn5Var8;
        cn5 cn5Var9 = new cn5();
        x = cn5Var9;
        y = new cn5[]{cn5Var, cn5Var2, cn5Var3, cn5Var4, cn5Var5, cn5Var6, cn5Var7, cn5Var8, cn5Var9};
    }

    public cn5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static cn5 valueOf(String str) {
        return (cn5) Enum.valueOf(cn5.class, str);
    }

    public static cn5[] values() {
        return (cn5[]) y.clone();
    }

    public final void a() {
        mk7.g1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences g1 = mk7.g1();
        String str = this.a;
        mk7.g1().edit().putInt(str, g1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (mk7.g1().getInt(this.a, 0) < this.b) {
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

    public cn5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
