package defpackage;
public abstract class hke {
    public static qhe a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return qhe.NEVER;
                    }
                    return qhe.FAST_IF_RADIO_AWAKE;
                }
                return qhe.UNMETERED_OR_DAILY;
            }
            return qhe.UNMETERED_ONLY;
        }
        return qhe.DEFAULT;
    }
}
