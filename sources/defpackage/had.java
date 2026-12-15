package defpackage;
public final class had extends dp {
    public final byte e;

    public had(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !iad.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = fad.a;
                if (iad.b.b()) {
                    return jad.a.getStatics().isMultiProcessEnabled();
                }
                rfc.g("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!iad.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
