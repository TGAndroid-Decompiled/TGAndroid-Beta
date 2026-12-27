package defpackage;

import android.content.Context;
public final class rw8 implements hke {
    public static final ozb a = q7h.a(new d70((byte) 6));

    @Override
    public final jke a(Context context, lq2 lq2Var, boolean z, gl2 gl2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((hke) invoke).a(context, lq2Var, z, gl2Var);
        } catch (Exception e) {
            throw new ake(e);
        }
    }
}
