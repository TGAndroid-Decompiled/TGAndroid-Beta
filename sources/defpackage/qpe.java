package defpackage;
public abstract class qpe {
    public static zme a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return zme.NEVER;
                    }
                    return zme.FAST_IF_RADIO_AWAKE;
                }
                return zme.UNMETERED_OR_DAILY;
            }
            return zme.UNMETERED_ONLY;
        }
        return zme.DEFAULT;
    }
}
