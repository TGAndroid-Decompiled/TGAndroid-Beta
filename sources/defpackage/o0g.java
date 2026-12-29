package defpackage;
public final class o0g extends pp {
    public final byte e;

    public o0g(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !p0g.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = m0g.a;
                if (p0g.b.b()) {
                    return q0g.a.getStatics().isMultiProcessEnabled();
                }
                xwf.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!p0g.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
