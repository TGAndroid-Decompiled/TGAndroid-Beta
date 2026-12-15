package defpackage;
public abstract class n59 extends gb1 implements s36 {
    public final boolean a;

    public n59(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n59.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final s36 getReflected() {
        if (!this.a) {
            p36 compute = compute();
            if (compute != this) {
                return (s36) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        nfc.g("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final p36 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n59) {
            n59 n59Var = (n59) obj;
            if (getOwner().equals(n59Var.getOwner()) && getName().equals(n59Var.getName()) && getSignature().equals(n59Var.getSignature()) && dy5.a(getBoundReceiver(), n59Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof s36)) {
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
        p36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
