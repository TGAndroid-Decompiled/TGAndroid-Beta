package defpackage;
public abstract class lne {
    public static uke a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return uke.NEVER;
                    }
                    return uke.FAST_IF_RADIO_AWAKE;
                }
                return uke.UNMETERED_OR_DAILY;
            }
            return uke.UNMETERED_ONLY;
        }
        return uke.DEFAULT;
    }
}
