package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class mj5 {
    public static final mj5 d;
    public static final mj5 e;
    public static final mj5 f;
    public static final mj5 h;
    public static final mj5 n;
    public static final mj5 r;
    public static final mj5 s;
    public static final mj5 w;
    public static final mj5 x;
    public static final mj5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        mj5 mj5Var = new mj5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = mj5Var;
        mj5 mj5Var2 = new mj5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = mj5Var2;
        mj5 mj5Var3 = new mj5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = mj5Var3;
        mj5 mj5Var4 = new mj5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = mj5Var4;
        mj5 mj5Var5 = new mj5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = mj5Var5;
        mj5 mj5Var6 = new mj5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = mj5Var6;
        mj5 mj5Var7 = new mj5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = mj5Var7;
        mj5 mj5Var8 = new mj5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = mj5Var8;
        mj5 mj5Var9 = new mj5();
        x = mj5Var9;
        y = new mj5[]{mj5Var, mj5Var2, mj5Var3, mj5Var4, mj5Var5, mj5Var6, mj5Var7, mj5Var8, mj5Var9};
    }

    public mj5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static mj5 valueOf(String str) {
        return (mj5) Enum.valueOf(mj5.class, str);
    }

    public static mj5[] values() {
        return (mj5[]) y.clone();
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

    public mj5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
