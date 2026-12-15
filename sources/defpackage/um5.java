package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class um5 {
    public static final um5 d;
    public static final um5 e;
    public static final um5 f;
    public static final um5 h;
    public static final um5 n;
    public static final um5 r;
    public static final um5 s;
    public static final um5 w;
    public static final um5 x;
    public static final um5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        um5 um5Var = new um5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = um5Var;
        um5 um5Var2 = new um5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = um5Var2;
        um5 um5Var3 = new um5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = um5Var3;
        um5 um5Var4 = new um5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = um5Var4;
        um5 um5Var5 = new um5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = um5Var5;
        um5 um5Var6 = new um5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = um5Var6;
        um5 um5Var7 = new um5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = um5Var7;
        um5 um5Var8 = new um5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = um5Var8;
        um5 um5Var9 = new um5();
        x = um5Var9;
        y = new um5[]{um5Var, um5Var2, um5Var3, um5Var4, um5Var5, um5Var6, um5Var7, um5Var8, um5Var9};
    }

    public um5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static um5 valueOf(String str) {
        return (um5) Enum.valueOf(um5.class, str);
    }

    public static um5[] values() {
        return (um5[]) y.clone();
    }

    public final void a() {
        ij7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = ij7.e1();
        String str = this.a;
        ij7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (ij7.e1().getInt(this.a, 0) < this.b) {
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

    public um5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
