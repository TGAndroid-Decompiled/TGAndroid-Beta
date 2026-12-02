package defpackage;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
public final class c10 implements AudioManager.OnAudioFocusChangeListener {
    public final Handler a;
    public final AudioManager.OnAudioFocusChangeListener b;

    public c10(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
        this.b = onAudioFocusChangeListener;
        Looper looper = handler.getLooper();
        String str = hic.a;
        this.a = new Handler(looper, null);
    }

    @Override
    public final void onAudioFocusChange(int i) {
        hic.X(this.a, new ge(this, i, (byte) 3));
    }
}
