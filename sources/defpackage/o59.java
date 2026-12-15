package defpackage;
public abstract class o59 extends gb1 implements t36 {
    public final boolean a;

    public o59(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o59.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final t36 getReflected() {
        if (!this.a) {
            q36 compute = compute();
            if (compute != this) {
                return (t36) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        pfc.g("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final q36 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o59) {
            o59 o59Var = (o59) obj;
            if (getOwner().equals(o59Var.getOwner()) && getName().equals(o59Var.getName()) && getSignature().equals(o59Var.getSignature()) && ey5.a(getBoundReceiver(), o59Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof t36)) {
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
        q36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
