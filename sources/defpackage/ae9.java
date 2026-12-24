package defpackage;
public abstract class ae9 extends wc1 implements ha6 {
    public final boolean a;

    public ae9(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae9.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final ha6 getReflected() {
        if (!this.a) {
            ea6 compute = compute();
            if (compute != this) {
                return (ha6) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        yid.d("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final ea6 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ae9) {
            ae9 ae9Var = (ae9) obj;
            if (getOwner().equals(ae9Var.getOwner()) && getName().equals(ae9Var.getName()) && getSignature().equals(ae9Var.getSignature()) && q46.a(getBoundReceiver(), ae9Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof ha6)) {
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
        ea6 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
