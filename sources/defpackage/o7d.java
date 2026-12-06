package defpackage;
public final class o7d extends vo {
    public final byte e;

    public o7d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !p7d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = m7d.a;
                if (p7d.b.b()) {
                    return q7d.a.getStatics().isMultiProcessEnabled();
                }
                lec.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!p7d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
