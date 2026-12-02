package defpackage;
public abstract class gle {
    public static pie a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return pie.NEVER;
                    }
                    return pie.FAST_IF_RADIO_AWAKE;
                }
                return pie.UNMETERED_OR_DAILY;
            }
            return pie.UNMETERED_ONLY;
        }
        return pie.DEFAULT;
    }
}
