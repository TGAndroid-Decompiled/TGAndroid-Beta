package defpackage;
public abstract class ume {
    public static dke a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return dke.NEVER;
                    }
                    return dke.FAST_IF_RADIO_AWAKE;
                }
                return dke.UNMETERED_OR_DAILY;
            }
            return dke.UNMETERED_ONLY;
        }
        return dke.DEFAULT;
    }
}
