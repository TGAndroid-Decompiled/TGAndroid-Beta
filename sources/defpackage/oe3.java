package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
public final class oe3 {
    public final Context a;
    public Boolean b;

    public oe3(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
    }

    public final c20 a(e10 e10Var, ew4 ew4Var) {
        Boolean bool;
        boolean booleanValue;
        boolean z;
        ew4Var.getClass();
        int i = ew4Var.P;
        e10Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && i != -1) {
            Boolean bool2 = this.b;
            boolean z2 = false;
            if (bool2 != null) {
                booleanValue = bool2.booleanValue();
            } else {
                Context context = this.a;
                if (context != null) {
                    String parameters = a20.e(context).getParameters("offloadVariableRateSupported");
                    if (parameters != null && parameters.equals("offloadVariableRateSupported=1")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bool = Boolean.valueOf(z);
                    this.b = bool;
                } else {
                    bool = Boolean.FALSE;
                    this.b = bool;
                }
                booleanValue = bool.booleanValue();
            }
            String str = ew4Var.t;
            str.getClass();
            int c = ns7.c(str, ew4Var.l);
            if (c != 0 && i2 >= ovc.u(c)) {
                int i3 = ew4Var.O;
                if (i3 == -1) {
                    i3 = ovc.v(ew4Var.N);
                }
                if (i3 == 0) {
                    return c20.d;
                }
                try {
                    AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
                    if (i2 >= 33) {
                        int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, e10Var.b());
                        if ((directPlaybackSupport & 1) == 0) {
                            return c20.d;
                        }
                        if ((directPlaybackSupport & 3) == 3) {
                            z2 = true;
                        }
                        ?? obj = new Object();
                        obj.a = true;
                        obj.b = z2;
                        obj.c = booleanValue;
                        return obj.a();
                    } else if (i2 >= 31) {
                        int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, e10Var.b());
                        if (playbackOffloadSupport == 0) {
                            return c20.d;
                        }
                        ?? obj2 = new Object();
                        if (i2 > 32 && playbackOffloadSupport == 2) {
                            z2 = true;
                        }
                        obj2.a = true;
                        obj2.b = z2;
                        obj2.c = booleanValue;
                        return obj2.a();
                    } else if (!AudioManager.isOffloadedPlaybackSupported(build, e10Var.b())) {
                        return c20.d;
                    } else {
                        ?? obj3 = new Object();
                        obj3.a = true;
                        obj3.c = booleanValue;
                        return obj3.a();
                    }
                } catch (IllegalArgumentException unused) {
                    return c20.d;
                }
            }
            return c20.d;
        }
        return c20.d;
    }
}
