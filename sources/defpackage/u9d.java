package defpackage;
public final class u9d extends dp {
    public final byte e;

    public u9d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !v9d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = s9d.a;
                if (v9d.b.b()) {
                    return w9d.a.getStatics().isMultiProcessEnabled();
                }
                gfc.g("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!v9d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
