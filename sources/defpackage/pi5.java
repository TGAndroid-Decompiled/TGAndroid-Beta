package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class pi5 {
    public static final pi5 d;
    public static final pi5 e;
    public static final pi5 f;
    public static final pi5 h;
    public static final pi5 n;
    public static final pi5 r;
    public static final pi5 s;
    public static final pi5 w;
    public static final pi5 x;
    public static final pi5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        pi5 pi5Var = new pi5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = pi5Var;
        pi5 pi5Var2 = new pi5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = pi5Var2;
        pi5 pi5Var3 = new pi5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = pi5Var3;
        pi5 pi5Var4 = new pi5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = pi5Var4;
        pi5 pi5Var5 = new pi5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = pi5Var5;
        pi5 pi5Var6 = new pi5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = pi5Var6;
        pi5 pi5Var7 = new pi5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = pi5Var7;
        pi5 pi5Var8 = new pi5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = pi5Var8;
        pi5 pi5Var9 = new pi5();
        x = pi5Var9;
        y = new pi5[]{pi5Var, pi5Var2, pi5Var3, pi5Var4, pi5Var5, pi5Var6, pi5Var7, pi5Var8, pi5Var9};
    }

    public pi5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static pi5 valueOf(String str) {
        return (pi5) Enum.valueOf(pi5.class, str);
    }

    public static pi5[] values() {
        return (pi5[]) y.clone();
    }

    public final void a() {
        ef7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = ef7.e1();
        String str = this.a;
        ef7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (ef7.e1().getInt(this.a, 0) < this.b) {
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

    public pi5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
