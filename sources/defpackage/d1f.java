package defpackage;
public abstract class d1f {
    public static mye a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return mye.NEVER;
                    }
                    return mye.FAST_IF_RADIO_AWAKE;
                }
                return mye.UNMETERED_OR_DAILY;
            }
            return mye.UNMETERED_ONLY;
        }
        return mye.DEFAULT;
    }
}
