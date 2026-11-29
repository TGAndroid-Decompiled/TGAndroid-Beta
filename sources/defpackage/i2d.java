package defpackage;
public final class i2d extends dp {
    public final byte e;

    public i2d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !j2d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = g2d.a;
                if (j2d.b.b()) {
                    return k2d.a.getStatics().isMultiProcessEnabled();
                }
                xjc.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!j2d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
