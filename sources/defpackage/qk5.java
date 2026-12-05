package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class qk5 {
    public static final qk5 d;
    public static final qk5 e;
    public static final qk5 f;
    public static final qk5 h;
    public static final qk5 n;
    public static final qk5 r;
    public static final qk5 s;
    public static final qk5 w;
    public static final qk5 x;
    public static final qk5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        qk5 qk5Var = new qk5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = qk5Var;
        qk5 qk5Var2 = new qk5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = qk5Var2;
        qk5 qk5Var3 = new qk5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = qk5Var3;
        qk5 qk5Var4 = new qk5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = qk5Var4;
        qk5 qk5Var5 = new qk5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = qk5Var5;
        qk5 qk5Var6 = new qk5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = qk5Var6;
        qk5 qk5Var7 = new qk5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = qk5Var7;
        qk5 qk5Var8 = new qk5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = qk5Var8;
        qk5 qk5Var9 = new qk5();
        x = qk5Var9;
        y = new qk5[]{qk5Var, qk5Var2, qk5Var3, qk5Var4, qk5Var5, qk5Var6, qk5Var7, qk5Var8, qk5Var9};
    }

    public qk5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static qk5 valueOf(String str) {
        return (qk5) Enum.valueOf(qk5.class, str);
    }

    public static qk5[] values() {
        return (qk5[]) y.clone();
    }

    public final void a() {
        kh7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = kh7.e1();
        String str = this.a;
        kh7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (kh7.e1().getInt(this.a, 0) < this.b) {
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

    public qk5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
