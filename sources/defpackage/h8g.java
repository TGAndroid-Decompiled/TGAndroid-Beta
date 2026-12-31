package defpackage;
public final class h8g extends rp {
    public final byte e;

    public h8g(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !i8g.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = f8g.a;
                if (i8g.b.b()) {
                    return j8g.a.getStatics().isMultiProcessEnabled();
                }
                w7g.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!i8g.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
