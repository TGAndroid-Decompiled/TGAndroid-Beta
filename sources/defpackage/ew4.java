package defpackage;
public abstract class ew4 extends db1 implements dw4, v26 {
    private final int arity;
    private final int flags;

    public ew4(int r9, java.lang.Object r10, java.lang.Class r11, java.lang.String r12, java.lang.String r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew4.<init>(int, java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public t26 computeReflected() {
        vg9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ew4) {
            ew4 ew4Var = (ew4) obj;
            if (getName().equals(ew4Var.getName()) && getSignature().equals(ew4Var.getSignature()) && this.flags == ew4Var.flags && this.arity == ew4Var.arity && hx5.a(getBoundReceiver(), ew4Var.getBoundReceiver()) && hx5.a(getOwner(), ew4Var.getOwner())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof v26)) {
            return false;
        } else {
            return obj.equals(compute());
        }
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public v26 getReflected() {
        t26 compute = compute();
        if (compute != this) {
            return (v26) compute;
        }
        throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        int hashCode;
        if (getOwner() == null) {
            hashCode = 0;
        } else {
            hashCode = getOwner().hashCode() * 31;
        }
        return getSignature().hashCode() + ((getName().hashCode() + hashCode) * 31);
    }

    @Override
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        t26 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
