package defpackage;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
public final class a20 implements AudioManager.OnAudioFocusChangeListener {
    public final Handler a;
    public final AudioManager.OnAudioFocusChangeListener b;

    public a20(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
        this.b = onAudioFocusChangeListener;
        Looper looper = handler.getLooper();
        String str = lbf.a;
        this.a = new Handler(looper, null);
    }

    @Override
    public final void onAudioFocusChange(int i) {
        lbf.c0(this.a, new xe(this, i, (byte) 4));
    }
}
