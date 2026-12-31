package defpackage;
public final class gcf implements Runnable {
    public final byte a;
    public final hcf b;
    public final String c;

    public gcf(hcf hcfVar, String str, byte b) {
        this.a = b;
        this.b = hcfVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        hcf hcfVar = this.b;
        switch (b) {
            case 0:
                hcfVar.k0(str);
                return;
            default:
                if (str.equals(hcfVar.f) && !hcfVar.isFinishing()) {
                    hcfVar.finishFragment();
                    return;
                }
                return;
        }
    }
}
