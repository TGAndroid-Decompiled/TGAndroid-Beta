package defpackage;
public abstract class oy8 extends u91 implements hy5 {
    public final boolean a;

    public oy8(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy8.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final hy5 getReflected() {
        if (!this.a) {
            ey5 compute = compute();
            if (compute != this) {
                return (hy5) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        n1d.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final ey5 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oy8) {
            oy8 oy8Var = (oy8) obj;
            if (getOwner().equals(oy8Var.getOwner()) && getName().equals(oy8Var.getName()) && getSignature().equals(oy8Var.getSignature()) && us5.a(getBoundReceiver(), oy8Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof hy5)) {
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
        ey5 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
