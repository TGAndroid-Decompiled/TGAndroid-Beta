package defpackage;
public final class dnd extends eq {
    public final byte e;

    public dnd(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !end.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = bnd.a;
                if (end.b.b()) {
                    return fnd.a.getStatics().isMultiProcessEnabled();
                }
                yid.d("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!end.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
