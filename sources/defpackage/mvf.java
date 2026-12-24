package defpackage;
public final class mvf {
    public final boolean equals(Object obj) {
        if (obj == this || (obj instanceof mvf)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return -228219804;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=common, enableFirelog=true, firelogEventType=1}";
    }
}
