package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class nj5 {
    public static final nj5 d;
    public static final nj5 e;
    public static final nj5 f;
    public static final nj5 h;
    public static final nj5 n;
    public static final nj5 r;
    public static final nj5 s;
    public static final nj5 w;
    public static final nj5 x;
    public static final nj5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        nj5 nj5Var = new nj5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = nj5Var;
        nj5 nj5Var2 = new nj5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = nj5Var2;
        nj5 nj5Var3 = new nj5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = nj5Var3;
        nj5 nj5Var4 = new nj5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = nj5Var4;
        nj5 nj5Var5 = new nj5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = nj5Var5;
        nj5 nj5Var6 = new nj5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = nj5Var6;
        nj5 nj5Var7 = new nj5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = nj5Var7;
        nj5 nj5Var8 = new nj5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = nj5Var8;
        nj5 nj5Var9 = new nj5();
        x = nj5Var9;
        y = new nj5[]{nj5Var, nj5Var2, nj5Var3, nj5Var4, nj5Var5, nj5Var6, nj5Var7, nj5Var8, nj5Var9};
    }

    public nj5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static nj5 valueOf(String str) {
        return (nj5) Enum.valueOf(nj5.class, str);
    }

    public static nj5[] values() {
        return (nj5[]) y.clone();
    }

    public final void a() {
        fg7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = fg7.e1();
        String str = this.a;
        fg7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (fg7.e1().getInt(this.a, 0) < this.b) {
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

    public nj5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
