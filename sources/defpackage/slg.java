package defpackage;
public abstract class slg {
    public static bjg a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return bjg.NEVER;
                    }
                    return bjg.FAST_IF_RADIO_AWAKE;
                }
                return bjg.UNMETERED_OR_DAILY;
            }
            return bjg.UNMETERED_ONLY;
        }
        return bjg.DEFAULT;
    }
}
