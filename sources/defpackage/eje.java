package defpackage;
public abstract class eje {
    public static nge a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return nge.NEVER;
                    }
                    return nge.FAST_IF_RADIO_AWAKE;
                }
                return nge.UNMETERED_OR_DAILY;
            }
            return nge.UNMETERED_ONLY;
        }
        return nge.DEFAULT;
    }
}
