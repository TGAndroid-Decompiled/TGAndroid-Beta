package defpackage;

import android.content.Context;
public final class jv8 implements ryc {
    public static final sxb a = rlf.a(new f60((byte) 6));

    @Override
    public final tyc a(Context context, rp2 rp2Var, boolean z, mk2 mk2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((ryc) invoke).a(context, rp2Var, z, mk2Var);
        } catch (Exception e) {
            throw new kyc(e);
        }
    }
}
