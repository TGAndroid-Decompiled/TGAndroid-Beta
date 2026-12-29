package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
public final class oc3 {
    public final Context a;
    public Boolean b;

    public oc3(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
    }

    public final m20 a(n10 n10Var, et4 et4Var) {
        Boolean bool;
        boolean booleanValue;
        boolean z;
        et4Var.getClass();
        int i = et4Var.P;
        n10Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && i != -1) {
            Boolean bool2 = this.b;
            boolean z2 = false;
            if (bool2 != null) {
                booleanValue = bool2.booleanValue();
            } else {
                Context context = this.a;
                if (context != null) {
                    String parameters = k20.e(context).getParameters("offloadVariableRateSupported");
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
            String str = et4Var.t;
            str.getClass();
            int c = xn7.c(str, et4Var.l);
            if (c != 0 && i2 >= lbf.u(c)) {
                int i3 = et4Var.O;
                if (i3 == -1) {
                    i3 = lbf.v(et4Var.N);
                }
                if (i3 == 0) {
                    return m20.d;
                }
                try {
                    AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
                    if (i2 >= 33) {
                        int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, n10Var.b());
                        if ((directPlaybackSupport & 1) == 0) {
                            return m20.d;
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
                        int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, n10Var.b());
                        if (playbackOffloadSupport == 0) {
                            return m20.d;
                        }
                        ?? obj2 = new Object();
                        if (i2 > 32 && playbackOffloadSupport == 2) {
                            z2 = true;
                        }
                        obj2.a = true;
                        obj2.b = z2;
                        obj2.c = booleanValue;
                        return obj2.a();
                    } else if (!AudioManager.isOffloadedPlaybackSupported(build, n10Var.b())) {
                        return m20.d;
                    } else {
                        ?? obj3 = new Object();
                        obj3.a = true;
                        obj3.c = booleanValue;
                        return obj3.a();
                    }
                } catch (IllegalArgumentException unused) {
                    return m20.d;
                }
            }
            return m20.d;
        }
        return m20.d;
    }
}
