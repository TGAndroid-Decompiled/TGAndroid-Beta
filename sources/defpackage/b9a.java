package defpackage;
public final class b9a implements Runnable {
    public final byte a;
    public final hba b;
    public final h5d c;

    public b9a(hba hbaVar, h5d h5dVar, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = h5dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h5d h5dVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.getMessagesController().b4(h5dVar.pts, -1, h5dVar.pts_count);
                return;
            case 1:
                hbaVar.getMessagesController().b4(h5dVar.pts, -1, h5dVar.pts_count);
                return;
            default:
                hbaVar.getMessagesController().b4(h5dVar.pts, -1, h5dVar.pts_count);
                return;
        }
    }
}
