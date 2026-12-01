package defpackage;
public abstract class dke {
    public static mhe a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return mhe.NEVER;
                    }
                    return mhe.FAST_IF_RADIO_AWAKE;
                }
                return mhe.UNMETERED_OR_DAILY;
            }
            return mhe.UNMETERED_ONLY;
        }
        return mhe.DEFAULT;
    }
}
