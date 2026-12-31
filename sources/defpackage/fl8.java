package defpackage;

import android.content.Context;
public final class fl8 implements rmf {
    public static final nib a = cbi.a(new j60((byte) 6));

    @Override
    public final tmf a(Context context, jm2 jm2Var, boolean z, hh2 hh2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((rmf) invoke).a(context, jm2Var, z, hh2Var);
        } catch (Exception e) {
            throw new kmf(e);
        }
    }
}
