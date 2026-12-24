package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class ek8 implements dyc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final f38 d;
    public final Object e;
    public final Object f;

    public ek8(f38 f38Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = f38Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                ((dl8) f38Var).P0((boolean[]) obj4, this.b, this.c, (bk8) obj3, (pdb) obj, (l31) obj2);
                return;
            default:
                meb mebVar = (meb) f38Var;
                m75 m75Var = (m75) obj3;
                String str = (String) obj2;
                ((l31) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    wcb wcbVar = mebVar.O2;
                    if (wcbVar != null) {
                        if (m75Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wcbVar.a(this.b, this.c, z);
                    }
                    if (m75Var != null) {
                        cn.g3(new e75(m75Var, (byte) 3));
                        mebVar.P0 = true;
                    }
                    mebVar.dismiss();
                    return;
                }
                return;
        }
    }
}
