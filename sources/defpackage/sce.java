package defpackage;
public enum sce implements jze {
    LANDMARK_UNKNOWN(0),
    LANDMARK_NONE(1),
    LANDMARK_ALL(2),
    LANDMARK_CONTOUR(3);
    
    public final byte a;

    sce(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + sce.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
