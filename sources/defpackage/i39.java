package defpackage;
public abstract class i39 extends ya1 implements r16 {
    public final boolean a;

    public i39(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i39.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final r16 getReflected() {
        if (!this.a) {
            o16 compute = compute();
            if (compute != this) {
                return (r16) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        lec.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final o16 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i39) {
            i39 i39Var = (i39) obj;
            if (getOwner().equals(i39Var.getOwner()) && getName().equals(i39Var.getName()) && getSignature().equals(i39Var.getSignature()) && dw5.a(getBoundReceiver(), i39Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof r16)) {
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
        o16 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
