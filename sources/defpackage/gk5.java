package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class gk5 {
    public static final gk5 d;
    public static final gk5 e;
    public static final gk5 f;
    public static final gk5 h;
    public static final gk5 n;
    public static final gk5 r;
    public static final gk5 s;
    public static final gk5 w;
    public static final gk5 x;
    public static final gk5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        gk5 gk5Var = new gk5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = gk5Var;
        gk5 gk5Var2 = new gk5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = gk5Var2;
        gk5 gk5Var3 = new gk5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = gk5Var3;
        gk5 gk5Var4 = new gk5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = gk5Var4;
        gk5 gk5Var5 = new gk5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = gk5Var5;
        gk5 gk5Var6 = new gk5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = gk5Var6;
        gk5 gk5Var7 = new gk5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = gk5Var7;
        gk5 gk5Var8 = new gk5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = gk5Var8;
        gk5 gk5Var9 = new gk5();
        x = gk5Var9;
        y = new gk5[]{gk5Var, gk5Var2, gk5Var3, gk5Var4, gk5Var5, gk5Var6, gk5Var7, gk5Var8, gk5Var9};
    }

    public gk5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static gk5 valueOf(String str) {
        return (gk5) Enum.valueOf(gk5.class, str);
    }

    public static gk5[] values() {
        return (gk5[]) y.clone();
    }

    public final void a() {
        yg7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = yg7.e1();
        String str = this.a;
        yg7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (yg7.e1().getInt(this.a, 0) < this.b) {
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

    public gk5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
