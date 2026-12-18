package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class rr5 {
    public static final rr5 d;
    public static final rr5 e;
    public static final rr5 f;
    public static final rr5 h;
    public static final rr5 n;
    public static final rr5 r;
    public static final rr5 s;
    public static final rr5 w;
    public static final rr5 x;
    public static final rr5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        rr5 rr5Var = new rr5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = rr5Var;
        rr5 rr5Var2 = new rr5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = rr5Var2;
        rr5 rr5Var3 = new rr5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = rr5Var3;
        rr5 rr5Var4 = new rr5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = rr5Var4;
        rr5 rr5Var5 = new rr5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = rr5Var5;
        rr5 rr5Var6 = new rr5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = rr5Var6;
        rr5 rr5Var7 = new rr5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = rr5Var7;
        rr5 rr5Var8 = new rr5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = rr5Var8;
        rr5 rr5Var9 = new rr5();
        x = rr5Var9;
        y = new rr5[]{rr5Var, rr5Var2, rr5Var3, rr5Var4, rr5Var5, rr5Var6, rr5Var7, rr5Var8, rr5Var9};
    }

    public rr5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static rr5 valueOf(String str) {
        return (rr5) Enum.valueOf(rr5.class, str);
    }

    public static rr5[] values() {
        return (rr5[]) y.clone();
    }

    public final void a() {
        ep7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = ep7.e1();
        String str = this.a;
        ep7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (ep7.e1().getInt(this.a, 0) < this.b) {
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

    public rr5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
