package defpackage;
public final class czf implements ubf {
    public final byte a;
    public final dzf b;

    public czf(dzf dzfVar, byte b) {
        this.a = b;
        this.b = dzfVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dzf dzfVar = this.b;
        fzf fzfVar = (fzf) obj;
        switch (b) {
            case 0:
                dzfVar.l = null;
                dzfVar.i = true;
                e5d e5dVar = dzfVar.j;
                if (e5dVar != null) {
                    fzf.o(e5dVar);
                }
                dzfVar.j = fzfVar.c;
                dzfVar.c();
                return;
            default:
                dzfVar.l = null;
                dzfVar.i = true;
                e5d e5dVar2 = dzfVar.j;
                if (e5dVar2 != null) {
                    fzf.o(e5dVar2);
                }
                dzfVar.j = fzfVar.c;
                dzfVar.c();
                return;
        }
    }
}
