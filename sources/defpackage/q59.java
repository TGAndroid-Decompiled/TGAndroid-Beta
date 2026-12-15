package defpackage;
public abstract class q59 extends gb1 implements v36 {
    public final boolean a;

    public q59(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q59.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final v36 getReflected() {
        if (!this.a) {
            s36 compute = compute();
            if (compute != this) {
                return (v36) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        rfc.g("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final s36 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q59) {
            q59 q59Var = (q59) obj;
            if (getOwner().equals(q59Var.getOwner()) && getName().equals(q59Var.getName()) && getSignature().equals(q59Var.getSignature()) && gy5.a(getBoundReceiver(), q59Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof v36)) {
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
        s36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
