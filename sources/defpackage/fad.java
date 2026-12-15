package defpackage;
public final class fad extends dp {
    public final byte e;

    public fad(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !gad.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = dad.a;
                if (gad.b.b()) {
                    return had.a.getStatics().isMultiProcessEnabled();
                }
                pfc.g("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!gad.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
