package defpackage;
public final class okd extends ep {
    public final byte e;

    public okd(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !pkd.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = mkd.a;
                if (pkd.b.b()) {
                    return qkd.a.getStatics().isMultiProcessEnabled();
                }
                nhc.i("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!pkd.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
