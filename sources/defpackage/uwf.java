package defpackage;
public final class uwf extends pp {
    public final byte e;

    public uwf(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !vwf.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = swf.a;
                if (vwf.b.b()) {
                    return wwf.a.getStatics().isMultiProcessEnabled();
                }
                qwf.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!vwf.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
