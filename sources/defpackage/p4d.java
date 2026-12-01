package defpackage;
public final class p4d extends bo {
    public final byte e;

    public p4d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !q4d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = n4d.a;
                if (q4d.b.b()) {
                    return r4d.a.getStatics().isMultiProcessEnabled();
                }
                hic.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!q4d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
