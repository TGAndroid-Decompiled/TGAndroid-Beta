package defpackage;
public abstract class k19 extends ua1 implements s06 {
    public final boolean a;

    public k19(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k19.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final s06 getReflected() {
        if (!this.a) {
            p06 compute = compute();
            if (compute != this) {
                return (s06) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        w7g.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final p06 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k19) {
            k19 k19Var = (k19) obj;
            if (getOwner().equals(k19Var.getOwner()) && getName().equals(k19Var.getName()) && getSignature().equals(k19Var.getSignature()) && lv5.a(getBoundReceiver(), k19Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof s06)) {
            return false;
        } else {
            return obj.equals(compute());
        }
    }

    public final int hashCode() {
        int hashCode = getName().hashCode();
        return getSignature().hashCode() + ((hashCode + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        p06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
