package defpackage;
public final class lsa implements Runnable {
    public final byte a;
    public final gta b;

    public lsa(gta gtaVar, byte b) {
        this.a = b;
        this.b = gtaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gta gtaVar = this.b;
        switch (b) {
            case 0:
                gtaVar.setVisibility(8);
                return;
            default:
                gtaVar.setVisibility(8);
                return;
        }
    }
}
