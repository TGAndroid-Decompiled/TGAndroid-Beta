package defpackage;
public final class j6f extends cq {
    public final byte e;

    public j6f(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !k6f.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = h6f.a;
                if (k6f.b.b()) {
                    return l6f.a.getStatics().isMultiProcessEnabled();
                }
                y5f.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!k6f.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
