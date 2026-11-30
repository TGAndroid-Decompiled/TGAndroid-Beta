package defpackage;
public abstract class iie {
    public static final xx2 a(xx2 xx2Var, xx2 xx2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) xx2Var.fold(bool, new hn2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) xx2Var2.fold(bool, new hn2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return xx2Var.plus(xx2Var2);
        }
        hn2 hn2Var = new hn2((byte) 3);
        g34 g34Var = g34.a;
        xx2 xx2Var3 = (xx2) xx2Var.fold(g34Var, hn2Var);
        xx2 xx2Var4 = xx2Var2;
        if (booleanValue2) {
            xx2Var4 = xx2Var2.fold(g34Var, new hn2((byte) 4));
        }
        return xx2Var3.plus(xx2Var4);
    }

    public static final xx2 b(fy2 fy2Var, xx2 xx2Var) {
        xx2 a = a(fy2Var.c(), xx2Var, true);
        cd3 cd3Var = op3.a;
        if (a != cd3Var && a.get(ak2.b) == null) {
            return a.plus(cd3Var);
        }
        return a;
    }

    public static final wcc c(kx2 kx2Var, xx2 xx2Var, Object obj) {
        wcc wccVar = null;
        if ((kx2Var instanceof hy2) && xx2Var.get(xcc.a) != null) {
            hy2 hy2Var = (hy2) kx2Var;
            while (true) {
                if (!(hy2Var instanceof mp3) && (hy2Var = hy2Var.getCallerFrame()) != null) {
                    if (hy2Var instanceof wcc) {
                        wccVar = (wcc) hy2Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (wccVar != null) {
                wccVar.T(xx2Var, obj);
            }
        }
        return wccVar;
    }
}
