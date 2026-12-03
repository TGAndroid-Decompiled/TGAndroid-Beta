package defpackage;
public final class r5d extends po {
    public final byte e;

    public r5d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !s5d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = p5d.a;
                if (s5d.b.b()) {
                    return t5d.a.getStatics().isMultiProcessEnabled();
                }
                qkc.e("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!s5d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
