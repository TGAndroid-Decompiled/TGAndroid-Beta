package defpackage;
public abstract class ic9 extends xb1 implements z86 {
    public final boolean a;

    public ic9(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic9.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final z86 getReflected() {
        if (!this.a) {
            w86 compute = compute();
            if (compute != this) {
                return (z86) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        nhc.i("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final w86 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ic9) {
            ic9 ic9Var = (ic9) obj;
            if (getOwner().equals(ic9Var.getOwner()) && getName().equals(ic9Var.getName()) && getSignature().equals(ic9Var.getSignature()) && j36.a(getBoundReceiver(), ic9Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof z86)) {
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
        w86 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
