package defpackage;
public abstract class s19 extends sa1 implements c16 {
    public final boolean a;

    public s19(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s19.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final c16 getReflected() {
        if (!this.a) {
            z06 compute = compute();
            if (compute != this) {
                return (c16) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        rkc.e("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final z06 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s19) {
            s19 s19Var = (s19) obj;
            if (getOwner().equals(s19Var.getOwner()) && getName().equals(s19Var.getName()) && getSignature().equals(s19Var.getSignature()) && pv5.a(getBoundReceiver(), s19Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof c16)) {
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
        z06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
