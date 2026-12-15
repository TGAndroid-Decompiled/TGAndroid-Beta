package defpackage;
public abstract class ope {
    public static xme a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return xme.NEVER;
                    }
                    return xme.FAST_IF_RADIO_AWAKE;
                }
                return xme.UNMETERED_OR_DAILY;
            }
            return xme.UNMETERED_ONLY;
        }
        return xme.DEFAULT;
    }
}
