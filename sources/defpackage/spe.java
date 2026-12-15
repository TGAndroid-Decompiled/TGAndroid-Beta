package defpackage;
public abstract class spe {
    public static bne a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return bne.NEVER;
                    }
                    return bne.FAST_IF_RADIO_AWAKE;
                }
                return bne.UNMETERED_OR_DAILY;
            }
            return bne.UNMETERED_ONLY;
        }
        return bne.DEFAULT;
    }
}
