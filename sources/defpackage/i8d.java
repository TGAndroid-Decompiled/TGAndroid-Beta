package defpackage;
public final class i8d extends cp {
    public final byte e;

    public i8d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !j8d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = g8d.a;
                if (j8d.b.b()) {
                    return k8d.a.getStatics().isMultiProcessEnabled();
                }
                ffc.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!j8d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
