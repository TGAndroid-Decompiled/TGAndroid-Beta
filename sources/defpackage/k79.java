package defpackage;
public abstract class k79 extends db1 implements g46 {
    public final boolean a;

    public k79(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k79.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final g46 getReflected() {
        if (!this.a) {
            d46 compute = compute();
            if (compute != this) {
                return (g46) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        xhc.g("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final d46 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k79) {
            k79 k79Var = (k79) obj;
            if (getOwner().equals(k79Var.getOwner()) && getName().equals(k79Var.getName()) && getSignature().equals(k79Var.getSignature()) && ry5.a(getBoundReceiver(), k79Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof g46)) {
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
        d46 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
