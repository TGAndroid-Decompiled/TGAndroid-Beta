package defpackage;
public abstract class m2f {
    public static vze a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return vze.NEVER;
                    }
                    return vze.FAST_IF_RADIO_AWAKE;
                }
                return vze.UNMETERED_OR_DAILY;
            }
            return vze.UNMETERED_ONLY;
        }
        return vze.DEFAULT;
    }
}
