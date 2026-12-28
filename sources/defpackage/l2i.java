package defpackage;
public final class l2i {
    public final boolean equals(Object obj) {
        if (obj == this || (obj instanceof l2i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 1269983555;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=vision-common, enableFirelog=true, firelogEventType=1}";
    }
}
