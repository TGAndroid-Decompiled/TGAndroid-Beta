package defpackage;
public final class h7d extends qo {
    public final byte e;

    public h7d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !i7d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = f7d.a;
                if (i7d.b.b()) {
                    return j7d.a.getStatics().isMultiProcessEnabled();
                }
                ucc.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!i7d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
