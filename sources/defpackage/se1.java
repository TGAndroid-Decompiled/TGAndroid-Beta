package defpackage;
public final class se1 implements Runnable {
    public final byte a;
    public final cvb b;

    public se1(cvb cvbVar, byte b) {
        this.a = b;
        this.b = cvbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cvb cvbVar = this.b;
        switch (b) {
            case 0:
                cvbVar.n();
                return;
            case 1:
                cvbVar.N0 = false;
                cvbVar.O0 = Integer.MIN_VALUE;
                cvbVar.invalidate();
                cvbVar.V0.setVisibility(0);
                cvbVar.W0.setVisibility(0);
                return;
            default:
                lvb lvbVar = cvbVar.V1;
                bvb bvbVar = lvbVar.b1;
                if (bvbVar != null) {
                    bvbVar.S = false;
                    bvbVar.b();
                    bvb bvbVar2 = lvbVar.b1;
                    bvbVar2.m(0L);
                    owd owdVar = bvbVar2.J;
                    if (owdVar != null) {
                        owdVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
