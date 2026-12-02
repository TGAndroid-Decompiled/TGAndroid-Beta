package defpackage;
public final class s5d extends po {
    public final byte e;

    public s5d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !t5d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = q5d.a;
                if (t5d.b.b()) {
                    return u5d.a.getStatics().isMultiProcessEnabled();
                }
                rkc.e("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!t5d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
