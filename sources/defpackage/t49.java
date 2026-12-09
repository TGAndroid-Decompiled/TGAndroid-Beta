package defpackage;
public abstract class t49 extends db1 implements w26 {
    public final boolean a;

    public t49(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t49.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final w26 getReflected() {
        if (!this.a) {
            t26 compute = compute();
            if (compute != this) {
                return (w26) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ffc.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final t26 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t49) {
            t49 t49Var = (t49) obj;
            if (getOwner().equals(t49Var.getOwner()) && getName().equals(t49Var.getName()) && getSignature().equals(t49Var.getSignature()) && hx5.a(getBoundReceiver(), t49Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof w26)) {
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
        t26 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
