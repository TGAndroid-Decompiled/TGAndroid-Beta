package defpackage;
public final class vld extends eq {
    public final byte e;

    public vld(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !wld.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = tld.a;
                if (wld.b.b()) {
                    return xld.a.getStatics().isMultiProcessEnabled();
                }
                bid.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!wld.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
