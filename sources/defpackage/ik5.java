package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class ik5 {
    public static final ik5 d;
    public static final ik5 e;
    public static final ik5 f;
    public static final ik5 h;
    public static final ik5 n;
    public static final ik5 r;
    public static final ik5 s;
    public static final ik5 w;
    public static final ik5 x;
    public static final ik5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        ik5 ik5Var = new ik5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = ik5Var;
        ik5 ik5Var2 = new ik5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = ik5Var2;
        ik5 ik5Var3 = new ik5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = ik5Var3;
        ik5 ik5Var4 = new ik5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = ik5Var4;
        ik5 ik5Var5 = new ik5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = ik5Var5;
        ik5 ik5Var6 = new ik5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = ik5Var6;
        ik5 ik5Var7 = new ik5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = ik5Var7;
        ik5 ik5Var8 = new ik5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = ik5Var8;
        ik5 ik5Var9 = new ik5();
        x = ik5Var9;
        y = new ik5[]{ik5Var, ik5Var2, ik5Var3, ik5Var4, ik5Var5, ik5Var6, ik5Var7, ik5Var8, ik5Var9};
    }

    public ik5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static ik5 valueOf(String str) {
        return (ik5) Enum.valueOf(ik5.class, str);
    }

    public static ik5[] values() {
        return (ik5[]) y.clone();
    }

    public final void a() {
        ah7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = ah7.e1();
        String str = this.a;
        ah7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (ah7.e1().getInt(this.a, 0) < this.b) {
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

    public ik5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
