package defpackage;
public final class mdd extends dp {
    public final byte e;

    public mdd(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !ndd.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = kdd.a;
                if (ndd.b.b()) {
                    return odd.a.getStatics().isMultiProcessEnabled();
                }
                xhc.g("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!ndd.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
