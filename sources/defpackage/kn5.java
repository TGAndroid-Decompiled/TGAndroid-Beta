package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class kn5 {
    public static final kn5 d;
    public static final kn5 e;
    public static final kn5 f;
    public static final kn5 h;
    public static final kn5 n;
    public static final kn5 r;
    public static final kn5 s;
    public static final kn5 w;
    public static final kn5 x;
    public static final kn5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        kn5 kn5Var = new kn5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = kn5Var;
        kn5 kn5Var2 = new kn5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = kn5Var2;
        kn5 kn5Var3 = new kn5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = kn5Var3;
        kn5 kn5Var4 = new kn5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = kn5Var4;
        kn5 kn5Var5 = new kn5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = kn5Var5;
        kn5 kn5Var6 = new kn5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = kn5Var6;
        kn5 kn5Var7 = new kn5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = kn5Var7;
        kn5 kn5Var8 = new kn5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = kn5Var8;
        kn5 kn5Var9 = new kn5();
        x = kn5Var9;
        y = new kn5[]{kn5Var, kn5Var2, kn5Var3, kn5Var4, kn5Var5, kn5Var6, kn5Var7, kn5Var8, kn5Var9};
    }

    public kn5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static kn5 valueOf(String str) {
        return (kn5) Enum.valueOf(kn5.class, str);
    }

    public static kn5[] values() {
        return (kn5[]) y.clone();
    }

    public final void a() {
        pk7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = pk7.e1();
        String str = this.a;
        pk7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (pk7.e1().getInt(this.a, 0) < this.b) {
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

    public kn5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
