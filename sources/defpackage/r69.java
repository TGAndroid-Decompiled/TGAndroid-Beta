package defpackage;
public abstract class r69 extends jb1 implements d46 {
    public final boolean a;

    public r69(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r69.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final d46 getReflected() {
        if (!this.a) {
            a46 compute = compute();
            if (compute != this) {
                return (d46) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        xwf.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final a46 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r69) {
            r69 r69Var = (r69) obj;
            if (getOwner().equals(r69Var.getOwner()) && getName().equals(r69Var.getName()) && getSignature().equals(r69Var.getSignature()) && vy5.a(getBoundReceiver(), r69Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof d46)) {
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
        a46 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
