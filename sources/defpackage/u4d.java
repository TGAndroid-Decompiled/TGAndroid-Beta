package defpackage;
public final class u4d extends bo {
    public final byte e;

    public u4d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !v4d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = s4d.a;
                if (v4d.b.b()) {
                    return w4d.a.getStatics().isMultiProcessEnabled();
                }
                nic.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!v4d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
