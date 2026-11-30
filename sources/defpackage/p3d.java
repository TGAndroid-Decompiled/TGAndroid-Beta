package defpackage;
public final class p3d extends co {
    public final byte e;

    public p3d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !q3d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = n3d.a;
                if (q3d.b.b()) {
                    return r3d.a.getStatics().isMultiProcessEnabled();
                }
                fhc.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!q3d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
