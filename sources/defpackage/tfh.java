package defpackage;
public abstract class tfh {
    public static ddh a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return ddh.NEVER;
                    }
                    return ddh.FAST_IF_RADIO_AWAKE;
                }
                return ddh.UNMETERED_OR_DAILY;
            }
            return ddh.UNMETERED_ONLY;
        }
        return ddh.DEFAULT;
    }
}
