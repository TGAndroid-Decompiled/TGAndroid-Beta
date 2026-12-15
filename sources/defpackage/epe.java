package defpackage;
public abstract class epe {
    public static nme a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return nme.NEVER;
                    }
                    return nme.FAST_IF_RADIO_AWAKE;
                }
                return nme.UNMETERED_OR_DAILY;
            }
            return nme.UNMETERED_ONLY;
        }
        return nme.DEFAULT;
    }
}
