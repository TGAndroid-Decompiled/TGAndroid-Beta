package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class am5 {
    public static final am5 d;
    public static final am5 e;
    public static final am5 f;
    public static final am5 h;
    public static final am5 n;
    public static final am5 r;
    public static final am5 s;
    public static final am5 w;
    public static final am5 x;
    public static final am5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        am5 am5Var = new am5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = am5Var;
        am5 am5Var2 = new am5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = am5Var2;
        am5 am5Var3 = new am5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = am5Var3;
        am5 am5Var4 = new am5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = am5Var4;
        am5 am5Var5 = new am5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = am5Var5;
        am5 am5Var6 = new am5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = am5Var6;
        am5 am5Var7 = new am5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = am5Var7;
        am5 am5Var8 = new am5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = am5Var8;
        am5 am5Var9 = new am5();
        x = am5Var9;
        y = new am5[]{am5Var, am5Var2, am5Var3, am5Var4, am5Var5, am5Var6, am5Var7, am5Var8, am5Var9};
    }

    public am5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static am5 valueOf(String str) {
        return (am5) Enum.valueOf(am5.class, str);
    }

    public static am5[] values() {
        return (am5[]) y.clone();
    }

    public final void a() {
        xi7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = xi7.e1();
        String str = this.a;
        xi7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (xi7.e1().getInt(this.a, 0) < this.b) {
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

    public am5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
