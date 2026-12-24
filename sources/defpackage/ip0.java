package defpackage;

import android.content.SharedPreferences;
public final class ip0 {
    public volatile boolean a;
    public volatile boolean b;

    public final boolean a() {
        if (!this.a) {
            synchronized (this) {
                if (!this.a) {
                    SharedPreferences sharedPreferences = xua.a;
                    sharedPreferences.contains("round_video_composition");
                    this.b = sharedPreferences.getBoolean("round_video_composition", true);
                    this.a = true;
                }
            }
        }
        return this.b;
    }
}
