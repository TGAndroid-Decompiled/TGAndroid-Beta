package defpackage;
public abstract class s2f {
    public static final u07 a = new u07((byte) 5);

    public static void a(int i, Object obj) {
        if (obj != null && !c(i, obj)) {
            ClassCastException classCastException = new ClassCastException(ss6.o(obj.getClass().getName(), " cannot be cast to ", emb.j(i, "kotlin.jvm.functions.Function")));
            uy5.e(classCastException, s2f.class.getName());
            throw classCastException;
        }
    }

    public static defpackage.wo2 b(defpackage.uhh r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s2f.b(uhh, boolean):wo2");
    }

    public static boolean c(int i, Object obj) {
        int i2;
        if (obj instanceof lx4) {
            if (obj instanceof ux4) {
                i2 = ((ux4) obj).getArity();
            } else if (obj instanceof uw4) {
                i2 = 0;
            } else if (obj instanceof ww4) {
                i2 = 1;
            } else if (obj instanceof kx4) {
                i2 = 2;
            } else if (obj instanceof mx4) {
                i2 = 3;
            } else {
                i2 = -1;
            }
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
