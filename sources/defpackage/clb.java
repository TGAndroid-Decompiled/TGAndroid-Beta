package defpackage;
public final class clb {
    public a7c a;
    public vh7 b;

    public final int a() {
        a7c a7cVar = this.a;
        if (a7cVar instanceof b7c) {
            return ((b7c) a7cVar).forwards;
        }
        if (a7cVar instanceof c7c) {
            return ((c7c) a7cVar).forwards;
        }
        return 0;
    }

    public final int b() {
        a7c a7cVar = this.a;
        if (a7cVar instanceof b7c) {
            return ((b7c) a7cVar).msg_id;
        }
        if (a7cVar instanceof c7c) {
            return ((c7c) a7cVar).story_id;
        }
        return 0;
    }

    public final int c() {
        a7c a7cVar = this.a;
        if (a7cVar instanceof b7c) {
            return ((b7c) a7cVar).reactions;
        }
        if (a7cVar instanceof c7c) {
            return ((c7c) a7cVar).reactions;
        }
        return 0;
    }

    public final int d() {
        a7c a7cVar = this.a;
        if (a7cVar instanceof b7c) {
            return ((b7c) a7cVar).views;
        }
        if (a7cVar instanceof c7c) {
            return ((c7c) a7cVar).views;
        }
        return 0;
    }
}
