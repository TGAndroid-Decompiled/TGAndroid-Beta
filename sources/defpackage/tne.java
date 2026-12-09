package defpackage;
public abstract class tne {
    public static cle a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return cle.NEVER;
                    }
                    return cle.FAST_IF_RADIO_AWAKE;
                }
                return cle.UNMETERED_OR_DAILY;
            }
            return cle.UNMETERED_ONLY;
        }
        return cle.DEFAULT;
    }
}
