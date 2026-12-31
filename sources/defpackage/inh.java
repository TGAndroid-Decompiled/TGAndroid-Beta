package defpackage;
public abstract class inh {
    public static rkh a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return rkh.NEVER;
                    }
                    return rkh.FAST_IF_RADIO_AWAKE;
                }
                return rkh.UNMETERED_OR_DAILY;
            }
            return rkh.UNMETERED_ONLY;
        }
        return rkh.DEFAULT;
    }
}
