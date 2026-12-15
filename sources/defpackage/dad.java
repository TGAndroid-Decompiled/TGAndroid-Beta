package defpackage;
public final class dad extends dp {
    public final byte e;

    public dad(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !ead.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = bad.a;
                if (ead.b.b()) {
                    return fad.a.getStatics().isMultiProcessEnabled();
                }
                nfc.g("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!ead.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
